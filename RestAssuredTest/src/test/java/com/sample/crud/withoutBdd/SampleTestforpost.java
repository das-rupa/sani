package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

public class SampleTestforpost {

	@Test
	public void SampleTestforCreate() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","sonali");
		
		jsonobj.put("projectName","HRM_12");
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		
		RequestSpecification req = RestAssured.given()
		.contentType("application/json")
		.body(jsonobj.toJSONString());
		
		Response resp = req.post("http://49.249.28.218:8091/addProject");
		resp.then().log().all();
		resp.then().assertThat().statusCode(201);
		
	}
	@Test
	public void getDataReadFromServer() {
		Response resp = RestAssured.get("http://49.249.28.218:8091/projects");
		//System.out.println(resp.prettyPrint());
		resp.then().assertThat().statusCode(200);
		resp.then().log().all();
		
	}
	@Test
	public void getUpdatetheTest() {
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","sonali");
		jsonobj.put("projectName","instagram_1");
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		
		//set the pre-condition
		given()
		.contentType("application/json")
		.body(jsonobj.toJSONString())
		.put("http://49.249.28.218:8091/project/NH_PROJ_339")
		
		//do the validation
		.then().log().all()
		.assertThat().statusCode(200);
	}
	@Test
	public void getPartialUpdatetheTest() {
		JSONObject jsonobj=new JSONObject();
		
		jsonobj.put("projectName","whatsapp_1");
	
		
		RequestSpecification req = RestAssured.given();
		req.contentType("application/json");
		req.body(jsonobj.toJSONString());
		
		Response resp = req.patch("http://49.249.28.218:8091/project/NH_PROJ_339");
		resp.then().log().all();
		resp.then().assertThat().statusCode(200);
	}
	@Test
	public void getDeletetheTest() {
		Response resp = RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_339");
		resp.then().assertThat().statusCode(204);
	}
}

