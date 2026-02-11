package Requestchainingg;

import static io.restassured.RestAssured.given;
import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import pojoclassutility.Projectpojo;

public class Scenario1_Deletepro {

	@Test
	public void postDataToServer() {
		Random random=new Random();
		int random1=random.nextInt(5000);
		
		//add a project inside server
		Projectpojo pobj= new Projectpojo("sonal","facebook_"+random1,0,"Created");
		
		Response resp = given().contentType(ContentType.JSON)
		.body(pobj)
		.when()
		.post("http://49.249.28.218:8091/addProject");
		resp.then()
		.assertThat().statusCode(201)
		.log().all();
		//capture project id from the response
		
        String projectid = resp.jsonPath().get("projectId");
		System.out.println(projectid);
		//delete project
		
		given().delete("http://49.249.28.218:8091/project/"+projectid)
		.then().log().all();
		
}
}
