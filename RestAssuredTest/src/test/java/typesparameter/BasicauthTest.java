package typesparameter;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class BasicauthTest {

	@Test
	public void sampleTest() {
		given().auth().basic("rmgyantra","rmgy@9999")
		.log().all().when().get("http://49.249.29.5:8091/login")
		.then().log().all();
	}
	
	@Test
	public void sampleTestt() {
		given().auth().digest("rmgyantra","rmgy@9999")
		.log().all().when().get("http://49.249.29.5:8091/login")    //http://49.249.29.5:8091
		.then().log().all();
	}
	
	@Test
	public void sampleeTestt() {
		given().auth().preemptive().basic("rmgyantra","rmgy@9999")
		.log().all().when().get("http://49.249.29.5:8091/login")
		.then().log().all();
	}
}
