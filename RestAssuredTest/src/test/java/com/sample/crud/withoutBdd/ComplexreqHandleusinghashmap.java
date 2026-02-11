package com.sample.crud.withoutBdd;

import java.io.File;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;


public class ComplexreqHandleusinghashmap {

	@Test
	public void postDataToServer() {
		HashMap<String,Object> map =new HashMap<>();
		map.put("createdBy","sonal");
		map.put("status","Created");
		map.put("teamSize",0);
		map.put("projectName","orange_2456sdfgh");
		
		given()
		.contentType(ContentType.JSON)
		.body(map)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.assertThat().statusCode(201)
		.log().all();
	}
	@Test
	public void postDataToServerr() {
		File fileobj=new File("./projj.json");
		
		given()
		.contentType(ContentType.JSON)
		.body(fileobj)
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		//.assertThat().statusCode(201)
		.log().all();
	}
}
