package pancardMock;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;


public class PaymentTest1 {

	@Test
	public void sampleTest() {
		JSONObject obj=new JSONObject();
		obj.put("creditcard","9912345671232");
		obj.put("cvv","123");
		obj.put("cardName","rupali");
		
		given().body(obj).when().post("http://localhost:8889/credit-card")
		.then().log().all();
		
		
		
		
		
		
		
	}
}
