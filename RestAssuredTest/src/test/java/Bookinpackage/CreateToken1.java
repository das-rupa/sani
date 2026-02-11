package Bookinpackage;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class CreateToken1 {

	@Test
	public void createTknTest() {
//		HashMap<String,Object> map=new HashMap<>();
		JSONObject map = new JSONObject();
		map.put("username", "admin");
		map.put("password", "password123");
		
		Response res = given().body(map).contentType(ContentType.JSON).when().post("https://restful-booker.herokuapp.com/auth");
		res.then().assertThat().statusCode(200).log().all();
		
	}
}
