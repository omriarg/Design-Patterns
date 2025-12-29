//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package testPkg.acptTests;

import java.util.Date;

public class DBSuggestedProjectInfo {
    public String firstName;
    public String lastName;
	public String phone;
	public String email;
    public String organization;
    public String projectName;
    public String description;
    public int numberOfHours;
    public String SubmitterID;
    public Date dateCreated;
    public DBSuggestedProjectInfo(String firstName, String lastName, String phone, String email,
                                  String organization, String projectName, String description,
                                  int numberOfHours,String submitterID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.organization = organization;
        this.projectName = projectName;
        this.description = description;
        this.numberOfHours = numberOfHours;
        this.SubmitterID = submitterID;
    }
    // Getters
    public void setDateCreated() {
        if(dateCreated == null)
            dateCreated = new Date();
    }
    public Date getDateCreated() {
        return dateCreated;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getPhone() {
        return phone;
    }
    public String getName() {
        return projectName;
    }

    public String getDescription() {
        return description;
    }

    public int getScope_inHours() {
        return numberOfHours;
    }
   public String getSubmitterID(){
        return SubmitterID;
   }


}