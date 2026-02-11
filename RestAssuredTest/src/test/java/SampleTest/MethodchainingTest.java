package SampleTest;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class MethodchainingTest {

	@Test
	public void getRequestTest() {
		get("https://reqres.in/api/users?page=2").prettyPrint();
	}
	
	@Test
	public void getRequestTest1() {
		get("https://reqres.in/api/users?page=2").then().log().all();
	}
}
