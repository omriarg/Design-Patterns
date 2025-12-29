//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package testPkg.acptTests;
import testPkg.acptTests.*;
import testPkg.acptTests.projectStatus;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;

;
public class ProjectSystem implements BridgeProject {
    private Vector<DBRegisteredProjectInfo> projects = new Vector<>();
    private int pidGenerator;
    private int accessCode=0;
    testPkg.acptTests.loginSystem loginSystem = new loginSystem(new DBData());
    public DBRegisteredProjectInfo findProject(int pid) {
        for(DBRegisteredProjectInfo p : projects) {// search for project via project ID
           if(p.getProjectId()== pid)
               return p;
        }
        return null;
    }
     public void registerNewTechnicalAdviser(String user, String password) {
         if (loginSystem.isLoggedIn(user) || loginSystem.login(user, password)) {
             for(DBRegisteredProjectInfo p : projects) {
                 ArrayList<String> studentList = p.getParticipants();
                 if(studentList.contains(user)) {//if this is the User's project add new technical advisor
                     DBSuggestedProjectInfo projectInfo = p.getProjectInfo();
                     if(p.getAcademicAdviser()==null || p.getAcademicAdviser()=="") {
                         p.setAcademicAdviser(user);
                     }
                 }
             }
         }
     }
     public void addNewStudent(String user,String password){
        if(!loginSystem.exists(user)) {
            loginSystem.addUser(user, password);
        }
     }
         public int registerToProject (String user, String pass, DBRegisteredProjectInfo registeredProject){
             // Ensure the user is logged in
             if (!loginSystem.isLoggedIn(user)) {
                 return -1; // User must be logged in
             }
             ArrayList<String> participants = registeredProject.getParticipants();
             // Ensure the user isn't already registered for the project
             if (participants.contains(user)) {
                 return -2; // User is already registered
             }
             // Ensure the project is available (status check)
             if (registeredProject.getProjectInfo().getDateCreated() == null ||
                     registeredProject.getStatus() != projectStatus.InReview) {
                 return -3; // Project is not available for registration
             }
             // Ensure there are at least two participants
             if (participants.size() < 1) { // User registering now will be the second participant
                 return -4; // Not enough participants
             }
             // Register the user to the project
             registeredProject.addStudent(user);
             // Update project status to InProgress if all conditions are met
             if (registeredProject.getParticipants().size() >= 2) {
                 registeredProject.setStatus(projectStatus.InProgress);
             }
             return ++accessCode; // Return the project ID on successful registration
         }
         public int addNewProject (String user, String pass, DBSuggestedProjectInfo project){
             if (project.getName() == "" || project.getDescription() == "") {// check for empty fields
                 return 0;
             }
             int project_Scope = project.getScope_inHours();
             if (project_Scope < 200 || project_Scope > 300) {// check if Scope in hours is valid
                 return 0;
             }
             if (!loginSystem.isLoggedIn(user)) {// TODO - create login system
                 return 0;
             }
             if (hasBeenSubmitted(project.getName()))// check if exists another project by the same name, in the same year
             {
                 return 0;
             }
             DBRegisteredProjectInfo acceptedProject = new DBRegisteredProjectInfo();//create registered project entry
             acceptedProject.setProjectId(++pidGenerator);//create unique PID
             ArrayList<String> participants = acceptedProject.getParticipants();//add submitter to project Participants
             participants.add(user);
             projectStatus status = projectStatus.InReview;//set project status as in Review
             acceptedProject.setStatus(status);
             acceptedProject.setProjectInfo(project);// save a copy of project Request, to save its information
             project.setDateCreated();//set Datecreated to NOW
             projects.add(acceptedProject);//save project in system
             return pidGenerator;
         }
         private boolean hasBeenSubmitted (String projectName)
         {//TODO - check if project by same name has been Submitted this year
             for (DBRegisteredProjectInfo p : projects) {
                 DBSuggestedProjectInfo projectInfo = p.getProjectInfo();
                 if (projectInfo.getName().equals(projectName)) {
                     if (projectInfo.getDateCreated().getYear() == new Date().getYear()) {
                         return true;
                     }
                 }
             }
             return false;
         }


     }

