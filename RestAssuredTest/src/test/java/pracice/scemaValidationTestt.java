package pracice;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import pojoclassutility.Projectpojo;
import static io.restassured.RestAssured.*;

public class scemaValidationTestt {

	@Test
	public void createDataTest() {
		Random random=new Random();
		int randomno=random.nextInt(5000);
		Projectpojo pj=new Projectpojo("sonal","whatsapp_"+randomno,0,"Created");
		given().contentType(ContentType.JSON).body(pj).when().post("49.249.28.218:8081/addProject")
		.then().assertThat().contentType(ContentType.JSON).log().all();
		
		
		
		
		
		
	}
}
