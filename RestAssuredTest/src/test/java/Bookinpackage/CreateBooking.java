package Bookinpackage;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;



public class CreateBooking {
	
	static String token1;
	static String iD;
	@Test(priority = 1)
	public void bookTest() {
		
		   Response reqbody = given().baseUri("https://restful-booker.herokuapp.com").contentType("application/json").body("{\r\n"
				+ "    \"firstname\" : \"rockky\",\r\n"
				+ "    \"lastname\" : \"patil\",\r\n"
				+ "    \"totalprice\" : 666,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2022-03-04\",\r\n"
				+ "        \"checkout\" : \"2023-01-11\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"poha\"\r\n"
				+ "}").when().post("/booking");
		   
			   reqbody.then().assertThat().statusCode(200).log().all().extract().response();
			   iD= reqbody.jsonPath().getString("bookingid");
				
				System.out.println(iD);
				
		}
	
	@Test(priority = 2)
	public void getToken() {
		
		JSONObject map = new JSONObject();
		map.put("username", "admin");
		map.put("password", "password123");
		
	
		
		Response res1 = given().body(map).contentType(ContentType.JSON).when().post("https://restful-booker.herokuapp.com/auth");
		res1.then().assertThat().statusCode(200).log().all().extract().response();
		 token1=res1.jsonPath().getString("token");
		 System.out.println(token1);
		
//    given().accept("application/json").cookie(token1,"6b65a848a96a621").when().get("https://restful-booker.herokuapp.com/booking/:1585");
//	 res1.then().assertThat().statusCode(200).log().all();
//		
	}
	
	@Test(priority = 3, dependsOnMethods = "bookTest")
	public void getBookings() {
		Response res1 = given().baseUri("https://restful-booker.herokuapp.com").accept("application/json").when().get("/booking/"+iD);
	 res1.then().assertThat().statusCode(200).log().all();
			
	}
	
	@Test(priority = 4 ,dependsOnMethods = {"bookTest", "getToken"})
	public void updatebookingTest() {
		 Response res = given().cookie("token",token1).baseUri("https://restful-booker.herokuapp.com").contentType("application/json").body("{\r\n"
		 		+ "    \"firstname\" : \"roni\",\r\n"
		 		+ "    \"lastname\" : \"royy\",\r\n"
		 		+ "    \"totalprice\" : 990,\r\n"
		 		+ "    \"depositpaid\" : true,\r\n"
		 		+ "    \"bookingdates\" : {\r\n"
		 		+ "        \"checkin\" : \"2012-04-08\",\r\n"
		 		+ "        \"checkout\" : \"2013-05-05\"\r\n"
		 		+ "    },\r\n"
		 		+ "    \"additionalneeds\" : \"Biriyani\"\r\n"
		 		+ "}").when().put("/booking/"+iD);
		 res.then().assertThat().statusCode(200).log().all();
		 
	}

	
   @Test(priority = 5 ,dependsOnMethods = {"bookTest","getToken"})
	public void ParcUpdateTest() {
		Response res = given().cookie("token",token1).baseUri("https://restful-booker.herokuapp.com").contentType("application/json")
				.body("{\r\n"
						+ "    \"firstname\" : \"ruhii1\",\r\n"
						+ "    \"lastname\" : \"dashsahoo\"\r\n"
						+ "}").when().patch("/booking/"+iD);
		res.then().assertThat().statusCode(200).log().all();
		
	}
   @Test(priority = 6 ,dependsOnMethods = {"bookTest","getToken"})
   public void deleteCookieTest() {
	   Response res = given().cookie("token",token1).baseUri("https://restful-booker.herokuapp.com").contentType("application/json").when()
	   .delete("/booking/"+iD);
	   res.then().assertThat().statusCode(201).log().all();
   }
}

