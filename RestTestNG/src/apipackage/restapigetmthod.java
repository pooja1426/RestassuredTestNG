package apipackage;

import java.util.List;

import org.testng.Assert;

import commonmethods.Trigger_API_Methods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class restapigetmthod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Step 1: Declare the expected results

		// Step 1.1 : Declare expected results of page parameters
		int exp_page = 1;
		int exp_per_page = 6;
		int exp_total = 12;
		int exp_total_pages = 2;

		// Step 1.2 : Declare expected results of data array(Json array)
		int[] exp_id = { 1, 2, 3, 4, 5, 6 };
		String[] exp_name = { "cerulean", "fuchsia rose", "true red", "aqua sky", "tigerlily", "blue turquoise" };
		int[] exp_year = { 2000, 2001, 2002, 2003, 2004, 2005 };
		String[] exp_color = { "#98B2D1", "#C74375", "#BF1932", "#7BC4C4", "#E2583E", "#53B0AE" };

		// Step 1.3 : Declare expected results of support

		String exp_url = "https://benhowdle.im/first-cto-playbook?utm_source=reqres&utm_medium=json&utm_campaign=referral";

		// Step 2 : Declare the needed variables
		String headername = "x-api-key";
		String headervalue = "reqres_2fd3dde8996c4ddf99507b3dbe3fcaa0";
		String hostname = "https://reqres.in/";
		String resource = "api/unknown";

		String endpoint = hostname + resource;

		for (int i = 0; i < 5; i++) {
			Response response = Trigger_API_Methods.Trigger_get_api(endpoint);

			// Step 3: Trigger the API

			// Step 4.1 : Build the request specification using RequestSpecification
			// RequestSpecification req_spec = RestAssured.given();
			// req_spec.header(headername, headervalue);

			// Step 4.2 : Trigger the API
			// Response response = req_spec.get(hostname + resource);

			// Step 5: Extract the status code
			int statuscode = response.statusCode();
			System.out.println(statuscode);
			if (statuscode != 200) {
				System.out.println(statuscode + " is not as expected hence retrying for " + i + " iteration");

			} else {

				// Step 6: Fetch the response body parameters
				ResponseBody responseBody = response.getBody();
				System.out.println(responseBody.asString());

				// Step 6.1 : Fetch page parameters

				int res_page = responseBody.jsonPath().getInt("page");
				int res_per_page = responseBody.jsonPath().getInt("per_page");
				int res_total = responseBody.jsonPath().getInt("total");
				int res_total_pages = responseBody.jsonPath().getInt("total_pages");

				// Step 6.1: Fetch Size of data array
				List<String> dataArray = responseBody.jsonPath().getList("data");
				int sizeofarray = dataArray.size();

				// Step 7 : Validation

				// Step 7.1 : Validate per page parameters
				Assert.assertEquals(res_page, exp_page);
				Assert.assertEquals(res_per_page, exp_per_page);
				Assert.assertEquals(res_total, exp_total);
				Assert.assertEquals(res_total_pages, exp_total_pages);

				// Step 7.2 : Validate data array
				for (int i1 = 0; i < sizeofarray; i++) {
					int data_id = responseBody.jsonPath().getInt("data[" + i + "].id");
					Assert.assertEquals(data_id, exp_id[i], "Id found at index " + i + " " + data_id
							+ " is not equal to id fetched from expected id array : " + exp_id[i]);
					String data_name = responseBody.jsonPath().getString("data[" + i + "].name");
					Assert.assertEquals(data_name, exp_name[i], "name found at index " + i + " " + data_name
							+ " is not equal to name fetched from expected name array : " + exp_name[i]);
					int data_year = responseBody.jsonPath().getInt("data[" + i + "].year");
					Assert.assertEquals(data_year, exp_year[i], "year found at index \" + i + \" \" + data_year\r\n"
							+ "					+ \" is not equal to year fetched from expected year array : \" + exp_year[i]);");
					String data_color = responseBody.jsonPath().getString("data[" + i + "].color");
					Assert.assertEquals(data_color, exp_color[i], "color found at index " + i + " " + data_color
							+ " is not equal to color fetched from expected color array : " + exp_color[i]);
				}

				// Step 7.3 : Validate support json
				Assert.assertEquals(responseBody.jsonPath().getString("support.url"), exp_url,
						"Validation of URL failed");
				break;
			}
		}
	}

}
