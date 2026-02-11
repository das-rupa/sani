package pojoclassutility;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import java.util.Random;


public class postreq_vai_pojoclassTest {

	@Test
	public void postDataToServer() {
		Random random=new Random();
		int random1=random.nextInt(5000);
		Projectpojo pobj= new Projectpojo("sonal","facebook_"+random1,0,"Created");
		
		given().contentType(ContentType.JSON)
		.body(pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
		
	}
	@Test
	public void deleteData() {
		Response res = given().delete("http://49.249.28.218:8091/project/NH_PROJ_083");
		res.then().assertThat().statusCode(204).log().all();
	}
	
}

