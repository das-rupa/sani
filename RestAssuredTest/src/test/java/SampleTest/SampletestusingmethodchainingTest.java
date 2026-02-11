package SampleTest;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class SampletestusingmethodchainingTest {

	@Test
	public void getRequestTest() {
		RestAssured.get("https://reqres.in/api/users?page=2").prettyPrint();
	}
	
	}

