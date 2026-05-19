package practiceAPIforMOCK;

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

public class MOCKPRACTICEPOST {
	
	File logDir;
	String requestBody;
	String hostname;
	String resource;
	String endpoint;
	int ststuscode;
	Response response;
	
	@BeforeClass
	public void setup() {
		logDir = Utilities.CreateFolder("mockpractice");
		hostname="https://reqres.in/";
		resource="api/users";
		endpoint = hostname + resource;
		
	}
	
	@Test
	public void validatestatuscode() {
		requestBody ="{\r\n"+" \"name\":c\"morpheus\",\r\n"+" \"job\": \"leader\"\r\n"+"}";

		response = Trigger_API_Methods.Trigger_post_api(endpoint, requestBody);
		int statuscode = response.getStatusCode();
		Assert.assertEquals(statuscode, 201,"statuscode validation failed");
	}
	
	@Test
	public void validateResponseBody() {
		ResponseBody responsebody = response.getBody();
		//System.out.println(responsebody);
        System.out.println(responsebody.asString());
        
        JsonPath jsp_req = new JsonPath(requestBody);
        String req_name = jsp_req.getString("name");
        String req_job = jsp_req.getString("job");
        
        LocalDateTime currtime = LocalDateTime.now();
        String expdate = currtime.toString().substring(0,11);
        
        String res_name= responsebody.jsonPath().getString("name");
        System.out.println(res_name);
        String res_job = responsebody.jsonPath().getString("job");
        System.out.println(res_job);
		
	}
	
	@AfterClass
	public void createlogfile() throws IOException {
		Utilities.createLogFile("post_mock", logDir, ststuscode, endpoint,
				requestBody,response.getHeaders().toString(),response.getBody().asString());
	}
	
	

}
