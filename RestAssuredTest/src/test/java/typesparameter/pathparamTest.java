package typesparameter;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;


public class pathparamTest {

	@Test
	public void sampleTest() {
		given().queryParam("projectId","NH_PROJ_116")
		//.pathParam("projectId", "NH_PROJ_116")
		   //set the resource path and endpoint
		.when().get("http://49.249.28.218:8091/project")
		.then().log().all();
	}
	
	@Test
	public void queryParamTestt() {
		//set the query string
		given().queryParam("teamSize",0)
		.when().get("http://49.249.28.218:8091/project")
		.then().log().all();
	}
	
	@Test
	public void formParamTest() {
		//pass the sensitive data
		given().formParam("projectId","NH_PROJ_116")
		.log().all()
		.when().get("http://49.249.28.218:8091/project")
		.then().log().all();
	}
	
	@Test
	public void paramTest() {        //it is act like a form parameter in post api
		given().param("projectName","Demo770")
		.log().all()
		.when().get("http://49.249.28.218:8091/project")  //in get api it act like a query parameter
		.then().log().all();
	}
}
