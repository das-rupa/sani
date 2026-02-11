package Pracscr;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonPropertyOrder(           //jsonpropertyorder
	value= {"Created  By",
			"projectName",
			"teamSize",
			"status"
	}
		)
@JsonIgnoreProperties(
		value= {"teamSize"},allowSetters=true
		)
class Project {   //this is a pojo class
	
	//json object
	private String projectName;     	//java order
	@JsonProperty(value= "Created  By")
	private String CreatedBy;
	private int teamSize;
	private String status;
	
	public Project() {}
		
	
	
	public Project(String projectName, String createdBy, int teamSize, String status) {
		super();
		this.projectName = projectName;
		this.CreatedBy = createdBy;
		this.teamSize = teamSize;
		this.status = status;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getCreatedBy() {
		return CreatedBy;
	}

	public void setCreatedBy(String createdBy) {
		this.CreatedBy = createdBy;
	}

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
}
   
 //java object
  public class JacksonserTest {
	@Test
	public void serializeTest() throws StreamWriteException, DatabindException, IOException{
		Project pobj=new Project("orange_1","sonal",0,"Created");
		//convert java object to json
		ObjectMapper objm=new ObjectMapper();
		objm.writeValue(new File("./project.json"),pobj);
		System.out.println("===done===");
		
	}

	
	
	
}
