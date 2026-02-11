package pojoscript;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

     class Project {

	 
	 private  String projectName;
     private String projectStatus;
     private int teamSize;
     private  List<String> teamMember;
	 private ProjectManager projectManager1;
  

	    public Project(String projectName, String projectStatus, int teamSize, List<String> teamMember,
			ProjectManager projectManager1) {
		super();
		this.projectName = projectName;
		this.projectStatus = projectStatus;
		this.teamSize = teamSize;
		this.teamMember = teamMember;
		this.projectManager1 = projectManager1;
	}
		public void setProjectName(String projectName) {
	        this.projectName = projectName;
	    }
	    public String getProjectName() {
	        return projectName;
	    }
	    
	    public void setProjectStatus(String projectStatus) {
	        this.projectStatus = projectStatus;
	    }
	    public String getProjectStatus() {
	        return projectStatus;
	    }
	    
	    public void setTeamSize(int teamSize) {
	        this.teamSize = teamSize;
	    }
	    public int getTeamSize() {
	        return teamSize;
	    }
	    
	    public void setTeamMember(List<String> teamMember) {
	        this.teamMember = teamMember;
	    }
	    public List<String> getTeamMember() {
	        return teamMember;
	    }
	    
	    public void setProjectManager(ProjectManager projectManager) {
	        this.projectManager1 = projectManager;
	    }
	    public ProjectManager getProjectManager() {
	        return projectManager1;
	    }
	    
	}


      class ProjectManager {
       
    	  private String name;
          private String empId;
      

     public ProjectManager(String name, String empId) {
			super();
			this.name = name;
			this.empId = empId;
		}
	public void setName(String name) {
     this.name = name;
     }
     public String getName() {
     return name;
    }
 
     public void setEmpId(String empId) {
     this.empId = empId;
    }
    public String getEmpId() {
     return empId;
 }
    
 
}
  

public class RunPojo {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		//arraylist<string> is casted to list of string
		List<String> lst=new ArrayList<String>();
		lst.add("Jhon");
		
		lst.add("devid");
		lst.add("stev");
		ProjectManager pm=new ProjectManager("sagar","tp01");
		Project pobj=new Project("rohan","Created",0, lst,pm);
		//System.out.println(Project.projectName);
		
		//using this class we are converting the java object to json file
		ObjectMapper objm=new ObjectMapper();
		objm.writeValue(new File("./docss.json"),pobj);
				
	}

	
}
