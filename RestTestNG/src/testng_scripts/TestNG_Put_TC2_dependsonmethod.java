package testng_scripts;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import commonmethods.Trigger_API_Methods;
import commonmethods.Utilities;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class TestNG_Put_TC2_dependsonmethod {
	String requestBody;
	String hostname;
	String resource;
	String endpoint;
	File logDir;
	Response response;
	int statuscode;

	@BeforeClass
	public void SetUp() {
		logDir = Utilities.CreateFolder("Put_API");
		requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		hostname = "https://reqres.in/";
		resource = "api/users/2";
		endpoint = hostname + resource;
	}

	// validating status code for put method
	@Test(description ="Validating the status code is 200 for PUT API")
	public void statuscodevalidation() {
		response = Trigger_API_Methods.Trigger_put_api(endpoint, requestBody);
		int statuscode = response.getStatusCode();
		// System.out.println(statuscode);
		Assert.assertEquals(statuscode, 200, "validation for statuscode failed");
	}

	@Test(dependsOnMethods= {"statuscodevalidation"},description ="validating response body parameters for PUT API")
	public void validateResponseBody() {
		ResponseBody responseBody = response.getBody();
		System.out.println(response.getBody().asString());

		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");

		LocalDateTime currentDate = LocalDateTime.now();
		String expDate = currentDate.toString().substring(0, 11);

		String res_name = responseBody.jsonPath().getString("name");
		String res_job = responseBody.jsonPath().getString("job");
		String res_updatedAt = responseBody.jsonPath().getString("updatedAt");
		res_updatedAt = res_updatedAt.substring(0, 11);
		String res_meta_powered_by = responseBody.jsonPath().getString("_meta.powered_by");
		String res_meta_docs_url = responseBody.jsonPath().getString("_meta.docs_url");
		String res_meta_upgrade_url = responseBody.jsonPath().getString("_meta.upgrade_url");
		String res_meta_example_url = responseBody.jsonPath().getString("_meta.example_url");
		String res_meta_cta_label = responseBody.jsonPath().getString("_meta.cta.label");
		String res_meta_cta_url = responseBody.jsonPath().getString("_meta.cta.url");
		String res_meta_context = responseBody.jsonPath().getString("_meta.context");

		Assert.assertEquals(res_name, req_name, "Value of key Name is not as per expectation");
		Assert.assertEquals(res_job, req_job, "Value of key Job is not as per expectation");
		Assert.assertEquals(res_updatedAt, expDate, "Date validation failed");
		Assert.assertEquals(res_meta_powered_by, "ReqRes", "powered_by key validation failed");
		Assert.assertEquals(res_meta_docs_url, "https://app.reqres.in/documentation", "docs_url key validation failed");
		Assert.assertEquals(res_meta_upgrade_url, "https://app.reqres.in/upgrade", "upgrade_url key validation failed");
		Assert.assertEquals(res_meta_example_url, "https://app.reqres.in/examples/notes-app",
				"example_url key validation failed");
		Assert.assertEquals(res_meta_cta_label, "Get started", "getstarted key validation failed");
		Assert.assertEquals(res_meta_cta_url, "https://app.reqres.in/upgrade", "cta_url key validation failed");
		Assert.assertEquals(res_meta_context, "legacy_success", "context key validation failed");
	}

	@AfterClass
	public void LogFilecreation() throws IOException {
		Utilities.createLogFile("TC_Rest_Put_API", logDir, statuscode, endpoint, requestBody,
				response.getHeaders().toString(), response.getBody().asString());

	}

}
