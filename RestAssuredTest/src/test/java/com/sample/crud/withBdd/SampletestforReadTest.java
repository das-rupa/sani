package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;



public class SampletestforReadTest {

	@Test
	public void getDataReadFromServer() {
		given()
		.get("http://49.249.28.218:8091/projects").then().assertThat().statusCode(200).log().all();
		
}
	
	@Test
	public void getUpdatetheTest() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","sonali");
		jsonobj.put("projectName","twitter_1");
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		
		given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
		
		.when().put("http://49.249.28.218:8091/project/NH_PROJ_361")
		.then().assertThat().statusCode(200).log().all();
	}
	
	@Test
	public void getPartialupdateTest() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","sonali");
		jsonobj.put("projectName","swiggy_212");
		jsonobj.put("teamSize",0);
		
		given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
		
		.when().patch("http://49.249.28.218:8091/project/NH_PROJ_361")
		.then().assertThat().statusCode(200).log().all();
	}
	
	@Test
	public void getDeleteDataTest() {
		given()
		.when().delete("http://49.249.28.218:8091/project/NH_PROJ_361")
		.then().assertThat().statusCode(204);
	}
	}
