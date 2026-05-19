package apipackage;

//package RestAssuredReference;

import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

public class Soapapi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

		
				// Step 1 : Declare variables

				String req_body = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\r\n"
						+ "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">\r\n" + "  <soap:Body>\r\n"
						+ "    <NumberToDollars xmlns=\"http://www.dataaccess.com/webservicesserver/\">\r\n"
						+ "      <dNum>43</dNum>\r\n" + "    </NumberToDollars>\r\n" + "  </soap:Body>\r\n"
						+ "</soap:Envelope>\r\n" + "";

				String hostname = "https://www.dataaccess.com";

				String resource = "/webservicesserver/NumberConversion.wso";

				String headername = "Content-Type";

				String headervalue = "text/xml; charset=utf-8";

				// Step 2 : Trigger the SOAP API

				RestAssured.baseURI = hostname;

				String responseBody = given().header(headername, headervalue).body(req_body).when().post(resource).then()
						.extract().response().asString();

				System.out.println(responseBody);

				// Step 3 : Parse the response and extract response body parameter using XmlPath

				XmlPath xml_res = new XmlPath(responseBody);

				String res_param = xml_res.getString("NumberToDollarsResult");

				System.out.println(res_param);
				
				Assert.assertEquals(res_param, "forty three dollars","Expected result does not match with actual result");
				

			}

		

		
		

	}

