package encryption;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateProjinfoviaAESEncryption {

	@Test
	public void sampleTest() throws Exception {
		EncrypAndDecryptUtility ed = new EncrypAndDecryptUtility();

		String jBody = " { updateProject( projectId: \"NH_PROJ_***\" projectName: \"facebook333\", teamSize: 0, createdBy: \"rohan211\", createdOn: \"2024-07-05\", status: \"Created\")}";
		String jReqBody = ed.encrypt(jBody, "Ac03tEam@j!tu_#1");
		System.out.println(jReqBody);

		Response resp = given().body(jReqBody).when().post("http://49.249.28.218:8091/updateProject-graphql");
		resp.then().log().all();
//		String jRespBody = ed.decrypt("TrWg8L7HSSiYbY7nimdBRZBhzW2BeFJFUUbDMPxgb/OYz9vKGhQbUFIc8RwVvfzDjGLJZWWSWL8TlGNehcfaTZutlEZldty1VaJ5ILRh3ih1q61z7IEk8Y72PajnjTMSGtDN+7gPxRgb4vM4Nr1CR1SJc7d+hFBGjkEQTJHxnTuu3+DIpBW7WUO8fkSQJcwotXefi31lb2R7vui9TFhfdg==","Ac03tEam@j!tu_#1");
//		System.out.println(jRespBody);
		

}
	@Test
	public void getProject() throws Exception {
		EncrypAndDecryptUtility en=new EncrypAndDecryptUtility();
		String jsonBody="{findProject(projectId:\"NH_PROJ_***\"){ projectId projectName status createdBy teamSize }}";
		
		Response res = given().body(jsonBody).contentType(ContentType.JSON).when().post("http://49.249.28.218:8091/getProjectByProjectId");
		res.then().log().all();
	}
	@Test
	public void getallPro() {
		Response res = given().contentType(ContentType.JSON).when().get("http://49.249.28.218:8091/projects");
		res.then().assertThat().statusCode(200).log().all();
	}
	@Test
	public void getBySearchPro() {
		
		Response res = given().contentType(ContentType.JSON).queryParam("projectId","NH_PROJ_377").when().post("http://49.249.28.218:8091/project");
		res.then().assertThat().statusCode(200).log().all();
	}
	@Test
	public void searchProBasedonMultipleFactors() {
		given().contentType(ContentType.JSON).queryParam("?projectName=Bsnl_1701")
		.when().post("http://49.249.28.218:8091/project/**").then().assertThat().statusCode(200).log().all();
		
}
	@Test
	public void getProjStatusData() {
		Response res = given().contentType(ContentType.JSON).when().get("http://49.249.28.218:8091/project-status-data");
		res.then().assertThat().statusCode(200).log().all();
	}
	
	
	
	
	
}