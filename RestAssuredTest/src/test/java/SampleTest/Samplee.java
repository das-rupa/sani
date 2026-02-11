package SampleTest;

import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Samplee {

	@Test
	public void test1() {
		Response resp = RestAssured.get("https://reqres.in/api/users?page=2");
		System.out.println(resp.prettyPrint());
		
	}
}

