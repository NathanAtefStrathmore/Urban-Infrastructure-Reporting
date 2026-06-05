/*
   The Data Access Object responsible for all database operations related to infrastructure issues. It accepts an InfrastructureIssue object and persists it to the issues table. Like UserDAO, it is the sole owner of issue-related SQL — the controller builds the object, the DAO writes it to the database, and neither layer crosses into the other's territory.
    Responsibilities
    Own all SQL queries that touch the issues table — currently one INSERT statement for adding a new issue.
    Accept an InfrastructureIssue object as its input, extracting each field via getters to populate the query parameters.
    Call DBConnection.getConnection() to open a connection, then use a PreparedStatement with four ? placeholders for safe parameterised insertion.
    Use executeUpdate() (not executeQuery()) since an INSERT modifies data rather than returning rows.
    Omit issue_id from the INSERT statement deliberately — the database SERIAL column auto-generates the primary key on every insert.
    Catch any SQLException and log the stack trace, since the method returns void and has no value to return on failure.
    Serve as the extension point for future operations such as getAllIssues(), updateIssueStatus(), or deleteIssue().
    */

package classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class IssueDAO {
   public void addIssue(InfrastructureIssue issue){
       String sql = "INSERT INTO issues (issue_type, location, description, status)" +
                    "VALUES (?,?,?,?)";

       try {
           DBConnection conn = new DBConnection();
           PreparedStatement stmt = conn.con.prepareStatement(sql);

           stmt.setString(1, issue.getIssueType());
           stmt.setString(2, issue.getLocation());
           stmt.setString(3, issue.getDescription());
           stmt.setString(4, issue.getStatus());

           ResultSet result = stmt.executeQuery();
           System.out.println("Query was successful");

       } catch (SQLException sqlException){
            System.out.println("Query was unsuccessful " + sqlException.getMessage());
       }
   }
}
