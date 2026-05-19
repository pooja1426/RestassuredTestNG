package practiceAPIforMOCK;
import  static io.restassured.RestAssured.given;

import java.time.LocalDateTime;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import io.restassured.response.ResponseBody;

public class Post_API_Practice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestbody ="{\r\n"+" \"name\" :\"morpheus\",\r\n"+" \"job\":\"leader\"\r\n"+"}";
		String headername1="Content-Type";
		String headervalue1="application/json";
		String headername2 = "x-api-key";
		String headervalue2="reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname ="https://reqres.in/";
		String resource = "api/users";
		String endpoint = hostname + resource;
		
		String response = given().header(headername1,headervalue1).header(headername2,headervalue2).
				body(requestbody).when().post(hostname+resource).then().extract().response().asString();
		System.out.println(response);
		
	     JsonPath jsp_req = new JsonPath(requestbody);
	     String req_name = jsp_req.getString("name");
	     String req_job = jsp_req.getString("job");
	     
	 
	     
	     JsonPath jsp_res = new JsonPath(response);
	     String res_name = jsp_res.getString("name");
	     System.out.println(res_name);
	     String res_job = jsp_res.getString("job");
	     System.out.println(res_job);
	     String res_id = jsp_res.getString("id");
	     System.out.println(res_id);
	     
	     LocalDateTime currtime = LocalDateTime.now();
	     String expdate = currtime.toString().substring(0,11);
	     
	     Assert.assertEquals(req_name,res_name,"name validation failed");
	     Assert.assertEquals(req_job,res_job,"job validation failed");
	     
	     

	}

}
