package typesparameter;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;


public class Auth_0_test2 {

	@Test
	public void sampleTestauth() {
		 Response resp = given().formParam("client_id","ninza-client")
		.formParam("client_secret","gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
		.formParam("grant_type","client_credentials")
		.when().post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		resp.then().log().all();
		 
		 //capture token from the response [keyclock(outh2.0)]
		String token = resp.jsonPath().get("access_token");
		 given().auth().oauth2(token)
		 .log().all().when().get("http://49.249.29.5:8091/projects")
		 .then().log().all();
	}
}

