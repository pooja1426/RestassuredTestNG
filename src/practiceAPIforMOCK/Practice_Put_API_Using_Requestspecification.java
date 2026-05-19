package practiceAPIforMOCK;

import java.time.LocalDateTime;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Practice_Put_API_Using_Requestspecification {

	//PUT_API using REQUESTSPECIFICATION class
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestbody = "{\r\n"+" \"name\": \"morpheus\",\r\n"+" \"job\": \"leader\"\r\n"+"}";
		String headername1="Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2="reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname ="https://reqres.in/";
		String resource ="api/users/2";
		String endpoint = hostname+resource;
		
		RequestSpecification req_spec = RestAssured.given();
		req_spec.header(headername1,headervalue1);
		req_spec.header(headername2,headervalue2);
		req_spec.body(requestbody);
		//req_spec.put(endpoint);
		
		Response response = req_spec.put(hostname+resource);
		System.out.println(response.asString());
		
		
		ResponseBody reponsebody = response.getBody();
		System.out.println(reponsebody.asString());
		
		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
		
		LocalDateTime currtime = LocalDateTime.now();
		String expdate = currtime.toString().substring(0,11);
		
		JsonPath jsp_req = new JsonPath(requestbody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		
		String res_name = reponsebody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = reponsebody.jsonPath().getString("job");
		System.out.println(res_job);
		String res_updatedAt = reponsebody.jsonPath().getString("updatedAt");
		res_updatedAt=res_updatedAt.substring(0,11);
		System.out.println(res_updatedAt);
		
		//validating response body parameters
		Assert.assertEquals(req_name,res_name,"name validation failed" );
		Assert.assertEquals(req_job,res_job,"job validation failed");
		Assert.assertEquals(res_updatedAt,expdate,"date validation failed");
		
		
		
		
		
		

	}

}
