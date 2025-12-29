//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package testPkg.acptTests;
import testPkg.acptTests.projectStatus;

import java.util.ArrayList;

public class DBRegisteredProjectInfo {
	private int projectId;
    private ArrayList<String> studentList = new ArrayList<String>();
	private String academicAdviser;
	private projectStatus status;
	private DBSuggestedProjectInfo projectInfo;
	public void addStudent(String student) {
		if(!studentList.contains(student))
		    studentList.add(student);
	}
	public void removeStudent(String student) {
		studentList.remove(student);
	}

	public void setAcademicAdviser(String academicAdviser) {
		if(academicAdviser != "" || academicAdviser!=null)
		    this.academicAdviser = academicAdviser;
	}
    public String getAcademicAdviser() {
		return academicAdviser;
	}
	public void setProjectId(int projectId) {
		if(projectId == 0)//make sure it is only set once
		this.projectId = projectId;
	}
	public void setStatus(projectStatus status) {
		this.status = status;
	}
	public int getProjectId() {return projectId;}
	public void setProjectInfo(DBSuggestedProjectInfo projectInfo) {
		this.projectInfo = projectInfo;
	}
	public DBSuggestedProjectInfo getProjectInfo() {
		return projectInfo;
	}
	public ArrayList getParticipants(){
		return studentList;
	}
	public projectStatus getStatus() {return status;}
}