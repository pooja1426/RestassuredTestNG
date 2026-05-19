package apipackage;

import io.restassured.RestAssured;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

import java.time.LocalDateTime;

import org.testng.Assert;


public class Restapi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Step 1 : Collect all needed data and store into local variables
		String requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		String headername1 = "Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2 = "reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users";
		
		https://reqres.in/api/my-app/collections/todos/records

		// Step 2 : Declare baseURI

		RestAssured.baseURI = hostname;

		// Step 3 : Configure the required parameters and extract the response using
		// given , when and then method

		String response = given().header(headername1, headervalue1).header(headername2, headervalue2)
				.body(requestBody).when().post(hostname + resource).then().extract().response().asString();

		System.out.println(response);
		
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

		JsonPath jsp_res = new JsonPath(response);

	        String res_name = jsp_res.getString("name");
		System.out.println(res_name);
		String res_job = jsp_res.getString("job");
		System.out.println(res_job);
		String res_id = jsp_res.getString("id");
		//System.out.println(res_id);
		String res_createdAt = jsp_res.getString("createdAt");
		res_createdAt = res_createdAt.substring(0, 11);
		String res_meta_powered_by = jsp_res.getString("_meta.powered_by");
		System.out.println(res_meta_powered_by);
		String res_meta_docs_url = jsp_res.getString("_meta.docs_url");
		System.out.println(res_meta_docs_url);
		String res_meta_cta_label = jsp_res.getString("_meta.cta.label");
		System.out.println(res_meta_cta_label);
		String res_meta_cta_url = jsp_res.getString("_meta.cta.url");
		System.out.println(res_meta_cta_url);
		String res_meta_context = jsp_res.getString("_meta.conext");
		System.out.println(res_meta_context);
	    Assert.assertEquals(res_name,req_name,"value of key name is not as per expectation");
		Assert.assertEquals(res_job,req_job,"value of key is not as per expectation");
		Assert.assertNotNull(res_id,"id in response is null");
		Assert.assertTrue(res_id.length()>=1," length of id is not greater than or equal to 1" );
		Assert.assertEquals(res_createdAt, expDate,"date validation failed");
		Assert.assertEquals(res_meta_powered_by,"ReqRes","powered_by key validation failed");
}

	}


