//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package acptTests;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DBData {
    // Data storage for names, student IDs, users, and students
    private final HashMap<String, String[]> names = new HashMap<>();
    private final List<String> studentIDs = new ArrayList<>();
    private final HashMap<String, String> users = new HashMap<>();
    private final HashMap<String, String> students = new HashMap<>();
    private final HashMap<String, String> user_to_id_map = new HashMap<>();
    // Constructor to initialize data
    public DBData() {
        // Populate names
        names.put("Moshe Mike", new String[]{"Moshe", "Mike"});
        names.put("Reena Doron", new String[]{"Reena", "Doron"});
        names.put("Rami Rami", new String[]{"Rami", "Rami"});

        // Populate student IDs
        studentIDs.add("11111111");
        studentIDs.add("22222222");
        studentIDs.add("33333333");
        studentIDs.add("444444444");

        // Populate users
        users.put("bAdmin", "bPassWord");
        users.put("tlv", "abcd1234");
        users.put("green", "house");

        // Populate students
        students.put("st1", "pass1");
        students.put("st2", "pass2");
        students.put("st3", "pass3");
        students.put("st4", "pass3");
        students.put("st5", "pass3");
        students.put("st6", "pass3");
    }

    // Methods to dynamically grow or interact with data

    // Add a name
    public void addName(String firstName, String lastName) {
        names.put(firstName + " " + lastName, new String[]{firstName, lastName});
    }

    // Add a student ID
    public void addStudentID(String studentID,String userName) {
        if (!studentIDs.contains(studentID)) {
            studentIDs.add(studentID);
            user_to_id_map.put(userName, studentID);
        }
    }

    // Add a user
    public void addUser(String username, String password) {
        users.put(username, password);
    }

    // Add a student
    public void addStudent(String username, String password) {
        students.put(username, password);
    }

    // Getters for data
    public HashMap<String, String[]> getNames() {
        return names;
    }

    public List<String> getStudentIDs() {
        return studentIDs;
    }

    public HashMap<String, String> getUsers() {
        return users;
    }

    public HashMap<String, String> getStudents() {
        return students;
    }
}
