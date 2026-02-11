package pancardMock;


import org.apache.commons.lang3.StringUtils;
import com.jayway.jsonpath.JsonPath;
import spark.Spark;


  public class CreditCardMock {

	public static void main(String[] args) {
		Spark.port(8889);
		Spark.post("/credit-card",(req,res)->{
			String response="";
			
			//capture data from response
			
			
			String card=JsonPath.read(req.body().toString(),"$.creditcard");
			if(StringUtils.equalsAny(card,"1234567123","9912345671232")) {
				response="{\"status\":\"payment success\"}";
				res.status(200);
			}else {
				response="{\"status\":\"payment failed\"}";
				res.status(404);
			}
			
			
			
			res.type("application/json");
			return response;
		});
		System.out.println("=====running=====");
			
			
			
			
		}
		
	}

