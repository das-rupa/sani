package Bookinpackage;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class getBookingIdofBook {

	@Test
	public void getid() {
		Response resp = given().contentType("application/json").when().get("https://restful-booker.herokuapp.com/booking");
		resp.then().assertThat().statusCode(200).log().all();
	}
}
