package apipackage;

import java.time.LocalDateTime;

import org.testng.Assert;

import commonmethods.Trigger_API_Methods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Restapiputmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Step 1 : Collect all needed data and store into local variables

		String requestBody = "{\r\n" + "    \"name\": \"morpheus\",\r\n" + "    \"job\": \"leader\"\r\n" + "}";
		String headername1 = "Content-Type";
		String headervalue1 = "application/json";
		String headername2 = "x-api-key";
		String headervalue2 = "reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users/2";
		String endpoint = hostname + resource;

		for (int i = 0; i < 5; i++) {
		Response response = Trigger_API_Methods.Trigger_put_api(endpoint, requestBody);

		// RequestSpecification req_spec = RestAssured.given();

		// Step 2.1 : Set the header value

		// req_spec.header(headername1, headervalue1);
		// req_spec.header(headername2, headervalue2);

		// Step 2.2 : Set the request body

		// req_spec.body(requestBody);

		// Step 2.3 : Trigger the API Request , extract the entire response and save it
		// into a variable of type Response class

		// Response response = req_spec.put(hostname + resource);
		
		// Step 3 : Extract the status code

		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
		if(statuscode!=200) { 
			   System.out.println(statuscode + " is not as expected hence retrying for " + i + " iteration");
					  }else {
						  
					  }
		ResponseBody responsebody = response.getBody();
		System.out.println(responsebody.asString());

		// parse request and response body

		JsonPath jsp_req = new JsonPath(requestBody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");

		LocalDateTime currDate = LocalDateTime.now();
		String expDate = currDate.toString().substring(0, 11);
		// String createdAt = currDate.toString().substring(0,11);

		String res_name = responsebody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responsebody.jsonPath().getString("job");
		System.out.println(res_job);
		// String res_id = responsebody.jsonPath().getString("id");
		// System.out.println(res_id);
		// String res_createdAt = responsebody.jsonPath().getString("createdAt");
		// res_createdAt = res_createdAt.substring(0,11);
		// System.out.println(res_createdAt);
		String res_updatedAt = responsebody.jsonPath().getString("updatedAt");
		res_updatedAt = res_updatedAt.substring(0, 11);
		String res_meta_powered_by = responsebody.jsonPath().getString("_meta.powered_by");
		System.out.println(res_meta_powered_by);
		String res_meta_docs_url = responsebody.jsonPath().getString("_meta.docs_url");
		System.out.println(res_meta_docs_url);
		String res_meta_upgrade_url = responsebody.jsonPath().getString("_meta.upgrade_url");
		System.out.println(res_meta_upgrade_url);
		String res_meta_example_url = responsebody.jsonPath().getString("_meta.example_url");
		System.out.println(res_meta_example_url);
		String res_meta_cta_label = responsebody.jsonPath().getString("_meta.cta.label");
		System.out.println(res_meta_cta_label);
		String res_meta_cta_url = responsebody.jsonPath().getString("_meta.cta.url");
		System.out.println(res_meta_cta_url);
		String res_meta_context = responsebody.jsonPath().getString("_meta.context");
		System.out.println(res_meta_context);

		// validation using ASSERTS

		Assert.assertEquals(req_name, res_name, "name validation not matched");
		Assert.assertEquals(req_job, res_job, "job validation not matched");
		// Assert.assertNotNull(res_id,"id validation not matched");
		// Assert.assertTrue(res_id.length()>=1," length of id is not greater than or
		// equal to 1" );
		Assert.assertEquals(res_updatedAt, expDate, "date validation failed");
		Assert.assertEquals(res_meta_powered_by, "ReqRes", "powered_by key validation failed");
		Assert.assertEquals(res_meta_docs_url, "https://app.reqres.in/documentation", "docs_url key validation failed");
		Assert.assertEquals(res_meta_upgrade_url, "https://app.reqres.in/upgrade", "upgrade_url key validation failed");
		Assert.assertEquals(res_meta_example_url, "https://app.reqres.in/examples/notes-app",
				"example_url key validation failed");
		Assert.assertEquals(res_meta_cta_label, "Get started", "getstarted key validation failed");
		Assert.assertEquals(res_meta_cta_url, "https://app.reqres.in/upgrade", "cta_url key validation failed");
		Assert.assertEquals(res_meta_context, "legacy_success", "context key validation failed");
		break;
		}
	}
	}


