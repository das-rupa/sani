package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;



public class SampletestforPost {

	@Test
	public void SampleTestforCreate() {
		
		//IT helps to build json key value pairs
		JSONObject jsonobj=new JSONObject();
		jsonobj.put("createdBy","Rahul");
		jsonobj.put("projectName","facebook");
		jsonobj.put("status","Created");
		jsonobj.put("teamSize",0);
		                     //convert the java object to json format string
		  given().contentType(ContentType.JSON).body(jsonobj.toJSONString())
		
		.when().post("http://49.249.28.218:8081/addProject")
		.then().assertThat().statusCode(201).log().all();
		
}
}



