/*
    The Data Access Object responsible for all database operations related to users. Currently its only job is login validation — it takes a username and password, queries the users table, and tells the controller whether the credentials matched. It is the only class in the project that knows the SQL for user-related queries, keeping that SQL out of the controller and UI layers entirely.
    Responsibilities
    Own all SQL queries that touch the users table — currently one SELECT query for login validation.
    Call DBConnection.getConnection() to obtain a database connection before executing any query.
    Use a PreparedStatement with ? placeholders to safely bind username and password parameters, preventing SQL injection.
    Execute the query and inspect the ResultSet — returning true if a matching row exists, false if not.
    Catch any SQLException and return false on failure, ensuring the controller always receives a usable boolean result regardless of database errors.
    Serve as the extension point for future user-related operations such as registerUser(), getUserById(), or updatePassword().
     */

package classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {


    public boolean validateLogin(String username, String password){
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            DBConnection conn = new DBConnection();
            PreparedStatement stmt = conn.con.prepareStatement(sql);

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet result = stmt.executeQuery();

            if (result.next()){
               return true;
            }

            else {
                return false;
            }
        } catch (SQLException sqle){
            System.out.println("SQL query unsuccessful " + sqle.getMessage());
            return false;
        }
    }
}
