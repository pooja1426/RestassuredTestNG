package practiceAPIforMOCK;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

import java.time.LocalDateTime;

import org.testng.Assert;

public class Practice_Post_API {
	
	//POST_API using given(),when(),then()
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String requestbody = "{\r\n"+" \"name\": \"morpheus\",\r\n"+" \"job\": \"leader\"\r\n"+"}";
		String headername1 ="Content-Type";
		String headervalue1="application/json";
		String headername2="x-api-key";
		String headervalue2="reqres_7de9acae62f642be8c4895eb3aa90444";
		String hostname = "https://reqres.in/";
		String resource = "api/users";
		String endpoint = hostname + resource;
		
		RestAssured.baseURI=hostname;
		
		String response=given().header(headername1,headervalue1).header(headername2,headervalue2).
				body(requestbody).when().post(hostname+resource).then().extract().response().asString();
		System.out.println(response);
		
		LocalDateTime currtime = LocalDateTime.now();
		String expdate = currtime.toString().substring(0,11);
		//parsing requestbody
		JsonPath jsp_req = new JsonPath(requestbody);
		String req_name = jsp_req.getString("name");
		String req_job = jsp_req.getString("job");
		//parsing responsebody
		JsonPath jsp_res = new JsonPath(response);
		String res_name =jsp_res.getString("name");
		System.out.println(res_name);
		String res_job = jsp_res.getString("job");
		System.out.println(res_job);
		String res_id = jsp_res.getString("id");
		System.out.println(res_id);
		String res_createdAt = jsp_res.getString("createdAt");
		res_createdAt = res_createdAt.substring(0,11);
		System.out.println(res_createdAt);
		String res_meta_powered_by = jsp_res.getString("_meta.powered_by");
		System.out.println(res_meta_powered_by);
		
		//validation response body parameters
		Assert.assertEquals(req_name,res_name,"name validation failed" );
		Assert.assertEquals(req_job,res_job,"job validation failed" );
		Assert.assertNotNull(res_id,"id validation failed" );
		Assert.assertEquals(res_createdAt,expdate,"date validation failed" );
		Assert.assertEquals("ReqRes",res_meta_powered_by,"reqres validation failed");

	}

}
