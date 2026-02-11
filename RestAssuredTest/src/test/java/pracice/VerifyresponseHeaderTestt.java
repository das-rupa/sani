package pracice;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import static  io.restassured.RestAssured.*;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;


public class VerifyresponseHeaderTestt {

	@Test
	public void verifyHeader() {
		 Response resp = given().get("http://49.249.28.218:8091/projects");
		 resp.then().log().all();
		long timetaken = resp.time();
		System.out.println(timetaken);
		long basesec = resp.timeIn(TimeUnit.SECONDS);
		System.out.println(basesec);
		resp.then().assertThat().time(Matchers.lessThan(2500l));
		resp.then().assertThat().time(Matchers.greaterThan(300l));
		resp.then().assertThat().time(Matchers.both(Matchers.lessThan(2500l)).and(Matchers.greaterThan(300l)));
	}
	
	@Test
	public void verifyResponsebodyvia_Jsonpath() {
		Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
		resp.then().log().all();
		resp.then().assertThat().body("numberOfElements",Matchers.greaterThanOrEqualTo(20));
		resp.then().assertThat().body("pageable.sort.unsorted",Matchers.equalTo(true));
		//resp.then().assertThat().body("content[0].projectId",Matchers.equalTo("NH_PROJ_203"));
		int dataa = resp.jsonPath().get("numberOfElements");
		System.out.println(dataa);
		boolean data1 = resp.jsonPath().get("pageable.sort.unsorted");
		System.out.println(data1);
	String idd = resp.jsonPath().get("content[1].projectId");
	System.out.println(idd);
    	ArrayList<String> lst=resp.jsonPath().get("content.projectName");
	System.out.println(lst);
	 // List<String>   lst = JsonPath.(resp.asString(),"content[*].projectName");
		
	
		
		
	}
}
