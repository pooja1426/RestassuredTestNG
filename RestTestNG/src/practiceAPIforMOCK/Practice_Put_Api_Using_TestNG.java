package practiceAPIforMOCK;

import java.io.File;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import commonmethods.Utilities;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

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
//import io.restassured.response.ResponseBody;
import io.restassured.response.ResponseBody;

public class Practice_Put_Api_Using_TestNG {

	// PUT_API using TestNG

	String requestBody;
	String endpoint;
	String hostname;
	String resource;
	File logDir;
	int statuscode;
	Response response;

	@BeforeClass
	public void setup() {

		logDir = Utilities.CreateFolder("Put_TestNG_Practicefor Mock");
		requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		hostname ="https://reqres.in/";
		resource = "api/users/2";
		endpoint = hostname + resource;
	}

	@Test
	public void validatestatuscose() {
		response = Trigger_API_Methods_MockPractice.Trigger_put_api(endpoint, requestBody);
		int statuscode = response.getStatusCode();
		//System.out.println(statuscode);
		Assert.assertEquals(statuscode, 200, "statuscode validation failed for put_api");
	}

	@Test
	public void validateResponseBody() {
		ResponseBody responseBody = response.getBody();
		System.out.println(responseBody);
		System.out.println(response.getBody().asString());

		LocalDateTime currtime = LocalDateTime.now();
		String expdate = currtime.toString().substring(0, 11);

		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");

		String res_name = responseBody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responseBody.jsonPath().getString("job");
		System.out.println(res_job);
		String res_updatedAt = responseBody.jsonPath().getString("updatedAt");
		res_updatedAt = res_updatedAt.substring(0, 11);
		System.out.println(res_updatedAt);

		// validating response body parameters
		Assert.assertEquals(req_name, res_name, "name validation failed");
		Assert.assertEquals(req_job, res_job, "job validation failed");
		Assert.assertEquals(res_updatedAt, expdate, "date validation failed");

	}

	@AfterClass
	public void Logfilecreation() throws IOException {
		Utilities.createLogFile("put_api_testng_practice", logDir, statuscode, endpoint, requestBody,
				response.getHeaders().toString(), response.getBody().asString());
	}

}
