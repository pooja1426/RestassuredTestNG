package apipackage;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;

import commonmethods.Trigger_API_Methods;
import commonmethods.Utilities;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class restapi1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		File logDir = Utilities.CreateFolder("Post_API");

		// Step 1 : Collect all needed data and store into local variables
		String requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		String headername1 = "Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2 = "reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users";
		String endpoint = hostname+resource;
		
		for (int i = 0; i < 5; i++) {
		Response response= Trigger_API_Methods.Trigger_post_api(endpoint, requestBody); //using trigger api common method
		
	//	RequestSpecification req_spec = RestAssured.given();

		// Step 2.1 : Set the header value

		//req_spec.header(headername1, headervalue1);
		//req_spec.header(headername2, headervalue2);

		// Step 2.2 : Set the request body

		//req_spec.body(requestBody);

		// Step 2.3 : Trigger the API Request , extract the entire response and save it
		// into a variable of type Response class

		//Response response = req_spec.post(hostname + resource);

		// Step 3 : Extract the status code

		int statusCode = response.statusCode();
		System.out.println(statusCode);
		
		 if(statusCode!=201) { System.out.println(statusCode +
		 " is not as expected hence retrying for " + i + " iteration");
		  }
		 else {
		
		ResponseBody responseBody = response.getBody();

		System.out.println(responseBody.asString());


		// Step 2 : Declare baseURI

		//RestAssured.baseURI = hostname;

		// Step 3 : Configure the required parameters and extract the response using
		// given , when and then method

		//String response = given().header(headername1, headervalue1).header(headername2, headervalue2)
				//.body(requestBody).when().post(hostname + resource).then().extract().response().asString();

		//System.out.println(response);
		
		//parse request and response body
		
		Utilities.createLogFile("TC_Rest_Post_API", logDir, statusCode, endpoint, requestBody,
				response.getHeaders().toString(), response.getBody().asString());

		
		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		

		// Additional Non Mandatory Step : Configure the required parameters and log
		// request header request
		// body , response header response body using given , when and then method
//		given().header(headername1, headervalue1).header(headername2, headervalue2).body(requestBody).log().all().when()
//				.post(hostname + resource).then().log().all();

		// Step 4 : Parse the request and response body
		
		LocalDateTime currDate = LocalDateTime.now();
		String expDate = currDate.toString().substring(0,11);

		//JsonPath jsp_res = new JsonPath(response);

	        String res_name = responseBody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responseBody.jsonPath().getString("job");
		System.out.println(res_job);
		String res_id = responseBody.jsonPath().getString("id");
		//System.out.println(res_id);
		String res_createdAt = responseBody.jsonPath().getString("createdAt");
		res_createdAt = res_createdAt.substring(0, 11);
		String res_meta_powered_by = responseBody.jsonPath().getString("_meta.powered_by");
		System.out.println(res_meta_powered_by);
		String res_meta_docs_url = responseBody.jsonPath().getString("_meta.docs_url");
		System.out.println(res_meta_docs_url);
		String res_meta_cta_label = responseBody.jsonPath().getString("_meta.cta.label");
		System.out.println(res_meta_cta_label);
		String res_meta_cta_url =responseBody.jsonPath().getString("_meta.cta.url");
		System.out.println(res_meta_cta_url);
		String res_meta_context = responseBody.jsonPath().getString("_meta.conext");
		System.out.println(res_meta_context);
	    Assert.assertEquals(res_name,req_name,"value of key name is not as per expectation");
		Assert.assertEquals(res_job,req_job,"value of key is not as per expectation");
		Assert.assertNotNull(res_id,"id in response is null");
		Assert.assertTrue(res_id.length()>=1," length of id is not greater than or equal to 1" );
		Assert.assertEquals(res_createdAt, expDate,"date validation failed");
		Assert.assertEquals(res_meta_powered_by,"ReqRes","powered_by key validation failed");
       break;
	}

}
	}	
	}
