package practiceAPIforMOCK;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class Practice_GET_API {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int exp_page = 1;
		int exp_per_page = 6;

		String headername = "x-api-key";
		String headervalue = "reqres_2fd3dde8996c4ddf99507b3dbe3fcaa0";
		String hostname = "https://reqres.in/";
		String resource = "api/unknown";
		String endpoint = hostname + resource;

		RequestSpecification req_spec = RestAssured.given();
		req_spec.header(headername, headervalue);

		Response response = req_spec.get(hostname + resource);
		System.out.println(response.asString());

		int statuscode = response.getStatusCode();
		System.out.println(statuscode);

		ResponseBody responsebody = response.getBody();
		System.out.println(responsebody.asString());

		int res_page = responsebody.jsonPath().getInt("page");
		System.out.println(res_page);
		int res_per_page = responsebody.jsonPath().getInt("per_page");
		System.out.println(res_per_page);

		Assert.assertEquals(exp_page, res_page, "page validation failed");
		Assert.assertEquals(exp_per_page, res_per_page, "per_page validation failed");

	}

}
