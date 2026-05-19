package practiceAPIforMOCK;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commonmethods.Trigger_API_Methods;
import commonmethods.Utilities;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class POST_API_PRACTICE_USING_TESTNG {
	
	File logDir;
	String requestbody;
	String hostname;
	String resource;
	String endpoint;
	Response response;
	int statuscode;

	
	@BeforeClass
	public void setup() {
		logDir = Utilities.CreateFolder("POSTPRACTICE2");
		 hostname = "https://reqres.in/";
		 resource = "api/users";
		endpoint = hostname + resource;
	}
	
	@Parameters({"req_name","req_job"})
	@Test(description = "validating status code for POST API")
	public void statuscodevalidation() {
		 requestbody = "{\r\n"+" \"name\":\"req_name\",\r\n"+" \"job\" :\"req_job\"\r\n"+"}";
		 response = Trigger_API_Methods.Trigger_post_api(endpoint, requestbody);
		statuscode = response.getStatusCode();
		System.out.println(statuscode);
		Assert.assertEquals(statuscode,201,"statuscode validation failed");
	}
	
	@Test(dependsOnMethods={"statuscodevalidation"},description="validating responsebody parametrs")
	public void validateresponsebody() {
		ResponseBody responsebody = response.getBody();
		System.out.println(responsebody.asString());
		
		JsonPath jsp_req = new JsonPath(requestbody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		
		LocalDateTime currtime = LocalDateTime.now();
		String exptime = currtime.toString().substring(0,11);
		
		String res_name = responsebody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responsebody.jsonPath().getString("job");
		System.out.println(res_job);
		Assert.assertEquals(req_name,res_name,"name validation failed");
		Assert.assertEquals(req_job,res_job,"job validation failed");
		
	}
	
	@AfterClass
	public void createlogfile() throws IOException {
	   Utilities.createLogFile("POSTPRACTICE2", logDir, statuscode, endpoint, requestbody,
			   response.getHeaders().toString(),response.getBody().asString());
		
	
	

		
	}
	
	

}
