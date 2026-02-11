package pancardMock;

import org.mockito.Mockito;

  //verify the pancard(business logic)

class PANCard{
	public  String isvalid(String panCard) {
		if(panCard.matches("[A-Z]{5}[0-9]{4}")==true) {
			return "is valid pan";
		}else {
			return "is invalid pan";
		}
	}
	
	//create the mocking solutions for above class(stub)
	
	public static PANCard getMockobj() {
		   
		//it is going to return the same class object
		 PANCard mocobj = Mockito.mock(PANCard.class);
		  Mockito.when(mocobj.isvalid("AASDW1234W")).thenReturn("valid pancard");
		  Mockito.when(mocobj.isvalid("UIOPL1232Q")).thenReturn("valid pancard");
		  Mockito.when(mocobj.isvalid("AASDW1234")).thenReturn(" is invalid pancard");
		  
		  return mocobj;
	  }
 
}



   public class MockingTestt {
	   public static void main(String[]args) {
		   PANCard obj = PANCard.getMockobj();
		   //Assert.assertEquals(obj.isvalid("AASDW1234D"),"valid pancard");
		   System.out.println(obj.isvalid("AASDW1234W"));
	   }

}
