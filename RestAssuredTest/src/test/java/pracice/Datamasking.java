package pracice;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

import java.io.File;

import pojoclassutility.Projectpojo;

public class Datamasking {

//	@Test
//	public void getDataReadFromServer() {
//		Response resp = RestAssured.get("http://49.249.28.218:8091/projects");
//		//System.out.println(resp.prettyPrint());
//		resp.then().assertThat().statusCode(200);
//		resp.then().log().all();
//		
		
	@Test
	public void test()   //200
	{
		Projectpojo pobj=new Projectpojo("rahul","whatsapp_1",0,"Created");
		given().config(RestAssured.config.logConfig(LogConfig.logConfig().blacklistHeader("Transfer-Encoding"))).body(pobj)
		.contentType(ContentType.JSON).when().get("http://49.249.28.218:8091/project/NH_PROJ_001").then().log().all();
	}
	@Test
	public void cookieTest() {      //200ef
		given().cookie("username","rmgyantraa").log().all().when().get("http://49.249.28.218:8091/project/NH_PROJ_001").then().log().all();
	}
	
	@Test
	public void uploadImagetest() {
		given().multiPart(new File("C:\\Users\\asima\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-10-08 151035.png\\")).when().post("http://49.249.28.218:8091/uploadFile")
		.then().log().all();
		
	}
	@Test
	public void uploadImageTestt() {
		File f=new File("C:\\Users\\asima\\OneDrive\\Pictures\\Screenshots\\Screenshot 2024-08-27 215124.png\\");
		given().body(f).when().post("http://49.249.28.218:8091/uploadFile").then().log().all();
	}
	@Test
	public void wireMockServerTest() {
		JSONObject jobj=new JSONObject();
		jobj.put("debitCardNum","1234567887654321");
		jobj.put("cvv","543");
		jobj.put("expDate","28/30");
		given().contentType(ContentType.JSON).body(jobj).when().post("http://localhost:9999/debitCard").then().log().all();
	}
	
	
	
}
