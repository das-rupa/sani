package pracice;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.util.List;


public class Verifydata_complexjsonPath {

	@Test
	public void sampleTest() {
	 Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
	 resp.then().log().all();
	 //List<String> lst=JsonPath.read(resp.asString(),".content[*].projectName");
//	 System.out.println(lst);
//	 for(String dataa:lst)
//	 {
//		 System.out.println(dataa);
//	 }
	}
	
	
	@Test
	public void dynamiXpath() {
		 Response response = given().get("http://49.249.28.218:8091/projects-paginated");
		                      //as string convert the full response body in to a plain string
		List<String> lists = JsonPath.read(response.asString(),".content[*].[?(@.projectName=='Googlee')].projectId");
		System.out.println(lists.get(0));
       String actualproid=lists.get(0);
       Assert.assertEquals(actualproid,"NH_PROJ_166");
       System.out.println("verify");
//      
	}
	 
	
//	 @Test
//	 public void sampleTestt() {0
//		 Response resp = given().get("http://49.249.28.218:8091/projects-paginated");
//		 resp.then().log().all();
//		 
//		 
		 
		 
	// }
	  
	  
	
	
	
	
	//}
	 }

