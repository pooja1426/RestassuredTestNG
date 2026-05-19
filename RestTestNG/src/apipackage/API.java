package apipackage;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;


public class API {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		String headername1 = "Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2 = "reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users";
		
		
		RestAssured.baseURI= hostname;
		
		String response = given().header(headername1,headervalue1).header(headername2,headervalue2).
				body(requestBody).when().
				post(hostname+resource).then().extract().response().asString();
		System.out.println(response);
		
		
		
		
		
		
		
		
		
		
		

	}

}
