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

public class practicepostestng {
	File logDir;
	String requestbody;
	String hostname;
	String resource;
	String endpoint;
	int statuscode;
	Response response;
	
	@BeforeClass
	public void setup() {
		logDir = Utilities.CreateFolder("postpractice");
		requestbody = "{\r\n"+" \"name\":\"morpheus\",\r\n"+" \"job\":\"leader\"\r\n"+"}";
		hostname="https://reqres.in/";
		resource="api/users";
		endpoint = hostname+resource;
	}
	
	@Test
	public void statuscodevalidate() {
		response = Trigger_API_Methods.Trigger_post_api(endpoint, requestbody);
		System.out.println(response.asString());
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode,201,"statuscode failed");
	}
	
	@Test
	public void ValidateResponseBody() {
		ResponseBody  responseBody= response.getBody();
		System.out.println(response.getBody().asString());

		JsonPath jsp_req = new JsonPath(requestbody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");

		//LocalDateTime currentDate = LocalDateTime.now();
		//String expDate = currentDate.toString().substring(0, 11);

		String res_name = responseBody.jsonPath().getString("name");
		String res_job = responseBody.jsonPath().getString("job");
		Assert.assertEquals(res_name, req_name, "Value of key Name is not as per expectation");
		Assert.assertEquals(res_job, req_job, "Value of key Job is not as per expectation");
	}
	
	@AfterClass
	public void createLogFile() throws IOException {
		Utilities.createLogFile("TC_Rest_Post_API", logDir, statuscode, endpoint, requestbody,
				response.getHeaders().toString(), response.getBody().asString());
	}
	

}
