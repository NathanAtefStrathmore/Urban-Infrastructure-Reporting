/*
    A plain data container that represents a single row from the users database table as a Java object. It holds no logic, no SQL, and no UI code — its only purpose is to carry user data (ID, username, password) between layers of the application. This kind of class is often called a POJO (Plain Old Java Object) or a model class.
    Responsibilities
    Declare three private fields — userId (int), username (String), and password (String) — that mirror the columns of the users table.
    Provide a constructor that accepts all three fields and assigns them to the instance, allowing a User object to be created in one line.
    Expose a public getter for each field (getUserId(), getUsername(), getPassword()) so other classes can read the data without being able to modify it.
    Keep all fields private and provide no setters, enforcing immutability — once a User is created, its data cannot be changed.
    Serve as the standard way to pass user data between the DAO layer and the controller layer without either layer knowing about the other.
     */

package classes;
import interfaces.User.UserID;
import interfaces.User.Username;
import interfaces.User.Password;


public class User implements UserID, Username, Password {
    private int userID;
    private String username, password;

    public User(int userID, String username, String password){
        this.userID = userID;
        this.username = username;
        this.password = password;
    }

    @Override
    public int getUserID() {
        return userID;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }
}
