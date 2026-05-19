package testng_scripts;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import POJO.Request.Post_Req_POJO;
import POJO.Request.Post_Req_POJO_LOMBOK;
import POJO.Response.Post_Res_POJO_LOMBOK;
import commonmethods.TestRetryAnalyzer;
import commonmethods.Trigger_API_Methods;
import commonmethods.Utilities;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;


public class TestNG_Post_LOMBOK_POJO_TC1 {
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
		Post_Req_POJO objPojo = new Post_Req_POJO();
		ObjectMapper objMap = new ObjectMapper();

		objPojo.setName("morpheus");
		objPojo.setJob("leader");

		requestBody = objMap.writeValueAsString(objPojo);

		System.out.println(requestBody);

		hostname = "https://reqres.in/";
		resource = "api/users";
		endpoint = hostname + resource;	}

	@Test(description = "Validate the Status code is 201", retryAnalyzer = TestRetryAnalyzer.class)
	public void executeandValidateStatusCode() {
		response = Trigger_API_Methods.Trigger_post_api(endpoint, requestBody);
		int StatusCode = response.getStatusCode();
		Assert.assertEquals(StatusCode, 201, "Status code validation failed");
	}

	@Test(dependsOnMethods = {
			"executeandValidateStatusCode" }, description = "Validate the response body parameters for Post API")
	public void validateResponseBody() {

		Post_Res_POJO_LOMBOK responseBody = response.as(Post_Res_POJO_LOMBOK.class);

		System.out.println(response.getBody().asString());

		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");

		LocalDateTime currentDate = LocalDateTime.now();
		String expDate = currentDate.toString().substring(0, 11);

		String res_name = responseBody.getName();
		String res_job = responseBody.getJob();
		String res_id = responseBody.getId();
		String res_createdAt = responseBody.getCreatedAt();
		res_createdAt = res_createdAt.substring(0, 11);

		String res_meta_powered_by = responseBody.get_meta().getPowered_by();
		String res_meta_docs_url = responseBody.get_meta().getDocs_url();
		String res_meta_cta_label = responseBody.get_meta().getCta().getLabel();

		Assert.assertEquals(res_name, req_name, "Value of key Name is not as per expectation");
		Assert.assertEquals(res_job, req_job, "Value of key Job is not as per expectation");
		Assert.assertNotNull(res_id, "Id in response is null");
		Assert.assertTrue(res_id.length() >= 1, "Length of Id is not greater than or equal to 1");
		Assert.assertEquals(res_createdAt, expDate, "Date validation failed");
		Assert.assertEquals(res_meta_powered_by, "ReqRes", "powered_by key validation failed");

	}

	@AfterClass
	public void createLogFile() throws IOException {
		Utilities.createLogFile("TC_Rest_Post_API_With_POJO", logDir, StatusCode, endpoint, requestBody,
				response.getHeaders().toString(), response.getBody().asString());
	}

}
