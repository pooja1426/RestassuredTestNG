package apipackage;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Getgetpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Step 2 : Declare the needed variables
				String headername = "x-api-key";
				String headervalue = "reqres_2fd3dde8996c4ddf99507b3dbe3fcaa0";
				String hostname = "https://reqres.in/";
				String resource = "api/unknown";

				String endpoint = hostname + resource;
				
				RequestSpecification req_spec = RestAssured.given();
				req_spec.header(headername, headervalue);

				// Step 4.2 : Trigger the API
				Response response = req_spec.get(hostname + resource);

				// Step 5: Extract the status code
				int statuscode = response.statusCode();
				System.out.println(statuscode);
				/*
				 * if (statuscode != 200) { System.out.println(statuscode +
				 * " is not as expected hence retrying for " + i + " iteration");
				 * 
				 * } else {
				 */

					// Step 6: Fetch the response body parameters
					ResponseBody responseBody = response.getBody();
					System.out.println(responseBody.asString());

					// Step 6.1 : Fetch page parameters

					int res_page = responseBody.jsonPath().getInt("page");
					int res_per_page = responseBody.jsonPath().getInt("per_page");
					int res_total = responseBody.jsonPath().getInt("total");
					int res_total_pages = responseBody.jsonPath().getInt("total_pages");


	}

}
