//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package testPkg.acptTests;

import java.util.HashSet;
import java.util.Set;

public class loginSystem {
    private final Set<String> currentlyLoggedIn = new HashSet<>(); // Stores logged in users
    private final DBData dbData; // Instance of DBData for accessing user data

    // Constructor to initialize DBData
    public loginSystem(DBData dbData) {
        this.dbData = dbData;
    }
    public boolean exists(String user){
        return dbData.getUsers().containsKey(user);
    }
    public void addUser(String user,String password){
        if(!exists(user)) {
            dbData.getUsers().put(user, password);
        }
    }
    // Login method that verifies username and password using DBData
    public boolean login(String username, String password) {
        if (dbData.getUsers().containsKey(username) && dbData.getUsers().get(username).equals(password)) {
            currentlyLoggedIn.add(username);
            return true;
        }
        return false; // Invalid login
    }

    // Checks if the user is logged in
    public boolean isLoggedIn(String username) {
        return currentlyLoggedIn.contains(username);
    }

    // Logs out a user
    public boolean logOut(String username) {
        if (isLoggedIn(username)) {
            currentlyLoggedIn.remove(username);
            return true;
        }
        return false; // User not logged in
    }
}
