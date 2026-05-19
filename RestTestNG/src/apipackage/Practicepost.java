package apipackage;

import java.time.LocalDateTime;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Practicepost {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		String headername1 = "Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2 = "reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users";
		String endpoint = hostname+resource;
		
		RequestSpecification req_spec = RestAssured.given();
		req_spec.header(headername1,headervalue1);
		req_spec.header(headername2,headervalue2);
		req_spec.body(requestBody);
		
		Response response = req_spec.post(hostname+resource);
		//System.out.println(response.asString());
		
		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
		
		ResponseBody responseBody = response.getBody();
		System.out.println(responseBody.asString());
		
		LocalDateTime currtime = LocalDateTime.now();
		String expdate = currtime.toString().substring(0,11);
		
		JsonPath jsp_req= new JsonPath(requestBody);
		String req_name= jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		
		String res_name = responseBody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responseBody.jsonPath().getString("job");
		System.out.println(res_job);
		String res_id = responseBody.jsonPath().getString("id");
		System.out.println(res_id);
		
		
		
		
		
		
		
		
		
		/*
		 * RequestSpecification req_spec = RestAssured.given();
		 * req_spec.header(headername1,headervalue1);
		 * req_spec.header(headername2,headervalue2); req_spec.body(requestBody);
		 * 
		 * Response response = req_spec.post(hostname+resource);
		 * System.out.println(response);
		 * 
		 * int statuscode = response.getStatusCode(); System.out.println(statuscode);
		 * 
		 * ResponseBody responsebody = response.getBody();
		 * System.out.println(responsebody);
		 * 
		 * JsonPath jsp_req = new JsonPath(requestBody); String req_name =
		 * jsp_req.getString("name"); String req_job = jsp_req.getString("job");
		 * 
		 * LocalDateTime currtime = LocalDateTime.now(); String expdate =
		 * currtime.toString().substring(0,11);
		 * 
		 * String res_name = responsebody.jsonPath().getString("name");
		 * System.out.println(res_name); String res_job =
		 * responsebody.jsonPath().getString("job"); System.out.println("job");
		 */
		

	}

}
