
package pracice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static  io.restassured.RestAssured.*;


public class AddmultipleProjectTest {

	@Test(dataProvider = "getData")
	public void sampleTest(String pName, String status) {
		//String pName="Google";
		//String status="Created";	
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"Rohan\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		
		given().contentType(ContentType.JSON).body(reqBody)
		.when().post("http://49.249.29.5:8091/addProject")
		.then().log().all();
	}
	
	@DataProvider
	public Object[][] getData() {
		//3 times or 2 data
		Object[][] objarr=new Object[3][2];
		objarr[0][0]= "Telegram_1";
		objarr[0][1]= "Created";
		
		objarr[1][0]= "Telegram_2";
		objarr[1][1]= "Created";
		
		objarr[2][0]="Telegram_3";
		objarr[2][1]= "Created";
		return objarr;
	}
}
