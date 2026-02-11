package Requestchainingg;

import static io.restassured.RestAssured.given;
import java.util.Random;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclassutility.Employeepojo;
import pojoclassutility.Projectpojo;

public class ScenarioaddEmployetoProject {

	@Test
	public void createEmpInDatabase() {
			Random random=new Random();
			int random1=random.nextInt(5000);
			
			//add a project inside server
			Projectpojo pobj= new Projectpojo("sonal","swiggy_"+random1,0,"Created");
			
			Response resp = given().contentType(ContentType.JSON)
			.body(pobj)
			.when()
			
			
			.post("http://49.249.28.218:8091/addProject");
			resp.then()
			.assertThat().statusCode(201)
			
			.log().all();
			//capture project id from the response
			
			String projectname = resp.jsonPath().get("projectName");
			//
			System.out.println(projectname);
			
			//add employee to same project
//			String designation, String dob, String email, String empName, double experience,
//			String mobileNo, String project, String role, String username
			
			
      Employeepojo emppogo=new Employeepojo("QaAnalyst","24/08/1999","sneha123@gmail.com","user_"+random1,15,"9678909876",projectname,"role_Employee","user_"+random1);
			
			
			Response res = given().contentType(ContentType.JSON)
					.body(emppogo)
					.when()
					.post("http://49.249.28.218:8091/employees");
					res.then()
					.assertThat().statusCode(201)
					.log().all();
	}
}
