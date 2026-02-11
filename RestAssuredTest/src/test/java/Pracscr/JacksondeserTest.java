package Pracscr;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class JacksondeserTest {
 @Test
	public void deserializeTest() throws StreamReadException, DatabindException, IOException{
		ObjectMapper objm=new ObjectMapper();
		Project pobj = objm.readValue(new File("./project.json"),Project.class);
		System.out.println(pobj.getProjectName());
		System.out.println(pobj.getCreatedBy());
		System.out.println(pobj.getTeamSize());
		System.out.println(pobj.getStatus());
	}
}


