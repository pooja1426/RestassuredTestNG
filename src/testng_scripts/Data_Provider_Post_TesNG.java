package testng_scripts;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commonmethods.Data_Providers;
import commonmethods.Trigger_API_Methods;
import commonmethods.Utilities;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class Data_Provider_Post_TesNG {
	File logDir;
	String requestBody;
	String hostname;
	String resource;
	String endpoint;
	int StatusCode;
	Response response;

	@BeforeClass
	public void testSetUp() {
		logDir = Utilities.CreateFolder("Post_API");
		hostname = "https://reqres.in/";
		resource = "api/users";
		endpoint = hostname + resource;
	}

	// @Parameters({"req_name","req_job"})
	@Test(dataProvider = "requestdata", dataProviderClass = Data_Providers.class)
	public void executeandValidateStatusCode(String req_name, String req_job) throws IOException {
		requestBody = "{\r\n" + "    \"name\": \"" + req_name + "\",\r\n" + "    \"job\": \"" + req_job + "\"\r\n"
				+ "}";

		response = Trigger_API_Methods.Trigger_post_api(endpoint, requestBody);
		int StatusCode = response.getStatusCode();
		Assert.assertEquals(StatusCode, 201, "Status code validation failed");

		ResponseBody responseBody = response.getBody();
		System.out.println(response.getBody().asString());

		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name1 = jsp_req.getString("name");
		String req_job1 = jsp_req.getString("job");

		LocalDateTime currentDate = LocalDateTime.now();
		String expDate = currentDate.toString().substring(0, 11);

		String res_name = responseBody.jsonPath().getString("name");
		String res_job = responseBody.jsonPath().getString("job");
		String res_id = responseBody.jsonPath().getString("id");
		String res_createdAt = responseBody.jsonPath().getString("createdAt");
		res_createdAt = res_createdAt.substring(0, 11);
		String res_meta_powered_by = responseBody.jsonPath().getString("_meta.powered_by");
		String res_meta_docs_url = responseBody.jsonPath().getString("_meta.docs_url");
		String res_meta_cta_label = responseBody.jsonPath().getString("_meta.cta.label");

		Assert.assertEquals(res_name, req_name, "Value of key Name is not as per expectation");
		Assert.assertEquals(res_job, req_job, "Value of key Job is not as per expectation");
		Assert.assertNotNull(res_id, "Id in response is null");
		Assert.assertTrue(res_id.length() >= 1, "Length of Id is not greater than or equal to 1");
		Assert.assertEquals(res_createdAt, expDate, "Date validation failed");
		Assert.assertEquals(res_meta_powered_by, "ReqRes", "powered_by key validation failed");

		String data = jsp_req.getString("name");
		Utilities.createLogFile("TC_Rest_Post_API_Data_Driven_Test"+data, logDir, StatusCode, endpoint, requestBody,
				response.getHeaders().toString(), response.getBody().asString());
	}

}
