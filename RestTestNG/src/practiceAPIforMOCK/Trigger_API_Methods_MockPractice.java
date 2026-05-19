package practiceAPIforMOCK;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Trigger_API_Methods_MockPractice {


	 static String headername1="Content-Type";
	 static String headervalue1 = "application/json";
	 static String headername2 = "x-api-key";
	 static String headervalue2="reqres_7de9acae62f642be8c4895eb3aa90444";
	 
	 public static Response Trigger_post_api(String endpoint,String requestBody) {
		 RequestSpecification req_spec = RestAssured.given();
			req_spec.header(headername1,headervalue1);
			req_spec.header(headername2,headervalue2);
			req_spec.body(requestBody);
			Response response =req_spec.post(endpoint);
			return response;
	 }
	 
	 public static Response Trigger_put_api(String endpoint,String requestBody) {
		 RequestSpecification req_spec = RestAssured.given();
			req_spec.header(headername1,headervalue1);
			req_spec.header(headername2,headervalue2);
			req_spec.body(requestBody);
			Response response =req_spec.put(endpoint);
			return response;
	 }
	 
	 public static Response trigger_get_api(String endpoint) {
		 

			RequestSpecification req_spec = RestAssured.given();
			req_spec.header(headername2,headervalue2);
			Response response = req_spec.get(endpoint);
			return response;
	 }

	}


