package pracice;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static  io.restassured.RestAssured.*;

public class VerifyresponseheaderTest {

	@Test
	public void verifyHeader() {
		given().get("http://49.249.28.218:8091/projects")
		.then().log().all();
	}
	
	@Test
	public void verifytheResponse() {
		 Response resp = given().get("http://49.249.28.218:8091/projects");
				 resp.then().log().all();
		 resp.then().assertThat().contentType(ContentType.JSON)
		 .statusLine("HTTP/1.1 200 ")
	 .statusCode(200)
	 .header("Transfer-Encoding","chunked").log().all();
	 
		 
		 
		 
		 
		 
	}
}
