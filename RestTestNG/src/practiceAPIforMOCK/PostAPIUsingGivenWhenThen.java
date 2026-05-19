package practiceAPIforMOCK;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

import  static io.restassured.RestAssured.given;

import java.time.LocalDateTime;

import org.testng.Assert;;

public class PostAPIUsingGivenWhenThen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestbody ="{\r\n"+" \"name\": \"morpheus\",\r\n"+" \"job\":\"leader\"\r\n"+"}";
		String headername1="Content-Type";
		String headervalue1="application/json";
		String headername2="x-api-key";
		String headervalue2="reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname ="https://reqres.in/";
		String resource = "api/users/2";
		String endpoint = hostname + resource;
		
		RequestSpecification req_spec = RestAssured.given();
		req_spec.header(headername1,headervalue1);
		req_spec.header(headername2,headervalue2);
		req_spec.body(requestbody);
		
		Response response = req_spec.post(hostname+resource);
		System.out.println(response.asString());
		
		int statuscode = response.getStatusCode();
		System.out.println(statuscode);
		
		ResponseBody  responsebody = response.getBody();
		System.out.println(responsebody.asString());
		
		JsonPath jsp_req = new JsonPath(requestbody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		
		String res_name = responsebody.jsonPath().getString("name");
		System.out.println(res_name);
		String res_job = responsebody.jsonPath().getString("job");
		System.out.println(res_job);
		Assert.assertEquals(req_name,res_name,"name validation failed");
		
		
		/*
		 * JsonPath jsp_req = new JsonPath(requestbody); String res_name
		 * =jsp_req.getString("name"); String res_job = jsp_req.getString("job");
		 */
		
		
		
		/*
		 * RestAssured.baseURI=hostname; String response =
		 * given().header(headername1,headervalue1).header(headername2,headervalue2).
		 * body(requestbody).when().post(hostname+resource).then().extract().response().
		 * asString(); System.out.println(response);
		 * 
		 * JsonPath jsp_req= new JsonPath(requestbody); String req_name =
		 * jsp_req.getString("name"); String req_job = jsp_req.getString("job");
		 * 
		 * LocalDateTime currtime = LocalDateTime.now(); String expdate =
		 * currtime.toString().substring(0,11);
		 * 
		 * JsonPath jsp_res = new JsonPath(response); String res_name =
		 * jsp_res.getString("name"); System.out.println(res_name); String res_job =
		 * jsp_res.getString("job"); System.out.println(res_job); String res_createdAt
		 * =jsp_res.getString("createdAt"); res_createdAt =
		 * res_createdAt.substring(0,11); String res_meta_powered_by =
		 * jsp_res.getString("_meta.powered_by");
		 * System.out.println(res_meta_powered_by);
		 * Assert.assertEquals(req_name,res_name,"name validation failed");
		 * Assert.assertEquals(req_job,res_job,"job validation failed");
		 * Assert.assertEquals(res_createdAt,expdate,"date validation failed");
		 */
		
		
		

	}

}
