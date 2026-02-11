package encryption;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class UpdatePayinfoviaAESEncryption {

	@Test
	public void sampleTest() throws Exception {
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();

		String jBody = "{ \"employee\": { \"empId\":\"NH_02939\", \"designation\": \"Analyst1713\", \"dob\": \"\", \"email\": \"niki@gmail.com\", \"empName\": \"nikil2959\", \"experience\": 10.0, \"mobileNo\": \"9937605332\", \"project\": \"NH_PROJ_234509\", \"role\": \"user\", \"username\": “niki@757” }, \"basicPlusVda\": 0.0, \"hra\": 0.0, \"insurance\": 0.0, \"lta\": 0.0, \"lwf\": 0.0, \"netPay\": 5000, \"payroll_id\": 2837, \"pf\": 0.0, \"pt\": 0.0, \"stat_bonus\": 0.0, \"status\": “Disabled” }";
		String jReqBody = ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
		System.out.println(jReqBody);

		Response resp = given().body(jReqBody).when().put("http://49.249.28.218:8091/payroll");
		resp.then().log().all();

	    String jRespBody = ed.decrypt("GqvTgaJhTNO67X3zffQAhl7BDGD89lLnXcqFv800QaiXO3GZC4EC4NVG7GpDiU3fO1UlijXW5lqRyKNgfU4yG0ishY5R1yComC0H9I/IQAjL1BOVIckwdTucula5EbqyxSlEMSqISHg3rRHHGeBByl1LmRo0EF9Deq18OzBbRYVNESy9TzmX6LjElXdO6e4wnlCvbmQ2Ktwyzj956Q+oynjW5/uCXr9JqutC1Dbt5WGR5sDoFRtLa553+hz8HBoE0JuzAz6zveAyw7Pwh+ZLiWZ9gp5bFqGLVr+sSqs3Oxs+H6kuR3fyDSDl2qAn1yFJsoLVBTZvb38DTYS66FWTOGMLTKNUBWBCnzeeGt+/xMnvv43VrITqluyX7O3ul9U3CewGX7WiHRjwd6CP9Bsoq1kxUnkrZ7sEogtFV2SvyIyUi0kFnTvRFKeRHgHyvw8lRuHn9Uz100e+G7MxJPWFT1DieJs0uesLdY+uWMQO+UMZuBV0mfDHSC2LRdcci4FHaSl6yZQQAnkDlR6BtGUfZAShrbVTAKqKJJMVSoJXiUhB80VZ14noUQwftIBj2pvF", "Ac03tEam@j!tu_#1");
		System.out.println(jRespBody);
	}
	}
		
		
		
		
		



		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//	EncrypAndDecryptUtility en=new EncrypAndDecryptUtility();
//	
//	String jbody="{ \"employee\": { \"empId\":\"NH_02939\", \"designation\": \"Accountant4564\", \"dob\": \"\", \"email\": \"niki123@gmail.com\", \"empName\": \"dasniki\", \"experience\": 15.0, \"mobileNo\": \"9876789098\", \"project\": \"NH_PROJ_14506\", \"role\": \"user\", \"username\": “niki@757” }, \"basicPlusVda\": 0.0, \"hra\": 0.0, \"insurance\": 0.0, \"lta\": 0.0, \"lwf\": 0.0, \"netPay\": 5000, \"payroll_id\": 2837, \"pf\": 0.0, \"pt\": 0.0, \"stat_bonus\": 0.0, \"status\": “Disabled” }\";\r\n"
//			+ "		String jReqBody = ed.encrypt(jBody, \"Ac03tEam@j!tu_#1\")};";
//	String jreqBody=en.encrypt(jbody,"AcO3tEam@j!tu_#1");
//	System.out.println(jreqBody);
//	Response res = given().body(jreqBody).when().put("http://49.249.29.5:8091/payroll");
//	res.then().log().all();
//	String respbody=en.decrypt(res.getBody().asString(),"AcO3tEam@j!tu_#1");
//	System.out.println(respbody);
//	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
//	public void sampleTest() throws Exception {
//		EncrypAndDecryptUtility en = new EncrypAndDecryptUtility();
//
//		String jbody = "{ \"employee\": { \"empId\": \"NH_02939\", \"designation\": \"Accountant4564\", \"dob\": \"\", \"email\": \"niki123@gmail.com\", \"empName\": \"dasniki\", \"experience\": 15.0, \"mobileNo\": \"9876789098\", \"project\": \"NH_PROJ_14506\", \"role\": \"user\", \"username\": \"niki@757\" }, \"basicPlusVda\": 0.0, \"hra\": 0.0, \"insurance\": 0.0, \"lta\": 0.0, \"lwf\": 0.0, \"netPay\": 5000, \"payroll_id\": 2837, \"pf\": 0.0, \"pt\": 0.0, \"stat_bonus\": 0.0, \"status\": \"Disabled\" }";
//
//	    String jreqBody = en.encrypt(jbody, "AcO3tEam@j!tu_#1");
//	    System.out.println("Encrypted Payload: " + jreqBody);
//
//	    Response res = given()
//	        .header("Content-Type", "text/plain") // Or "application/json" if expected
//	        .body(jreqBody)
//	        .when()
//	        .put("http://49.249.29.5:8091/payroll");
//
//	    res.then().log().all();
//	    System.out.println("Status Code: " + res.statusCode());
//	}
//}


		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

		
	




