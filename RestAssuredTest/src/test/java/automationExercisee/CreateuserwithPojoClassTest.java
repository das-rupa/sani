package automationExercisee;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateuserwithPojoClassTest {

	@Test
	public void createuser() {
		Random random=new Random();
		int ran = random.nextInt(5000);
		Postrequestvia_pojoClass ps=new Postrequestvia_pojoClass("deepakD","deepak1234@gmail.com","123456","Miss","3","11","1998","deepakk_"+ran,"das","conduent","5th cross road_marathali","Mahalaxshmipuram","India","5600010","karantaka","Bengaluru","9876789098");
		given().contentType(ContentType.JSON).body(ps).when().post("https://automationexercise.com/api/createAccount").then().log().all();
	}
}
