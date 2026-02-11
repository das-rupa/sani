package encryption;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class API_EncodeTest {
 
	@Test
	public void sampleTest() {
		//preemptive auth nd basic auth
		given().auth().preemptive().basic("rmgyantra","rmgy@9999")
	
		.when().get("http://49.249.29.5:8091/projects")
		
		.then().log().all();
	}
}
