/*
    A plain data container that represents a single row from the issues database table as a Java object. It is the central data structure of the application — every reported infrastructure problem (a pothole, a broken streetlight, etc.) becomes one instance of this class. Like User, it contains no logic, only data and accessors.
    Responsibilities
    Declare five private fields — issueId, issueType, location, description, and status — that map exactly to the columns of the issues database table.
    Provide a constructor that accepts all five fields so a complete issue object can be assembled in one call, whether from user input or from a database query result.
    Expose a public getter for each field so the DAO, controller, and view layers can read issue data without being able to alter it.
    Accept 0 as the issueId when an issue is being created for the first time, since the real ID is assigned by the database's SERIAL column on insert.
    Serve as the object passed into IssueDAO.addIssue() and, in future, returned from IssueDAO.getAllIssues() — the single agreed-upon shape of issue data across the whole application.
    */

package classes;

import interfaces.InfrastructureIssue.*;

public class InfrastructureIssue implements IssueID, IssueType, Location, Description, Status {
   private int issueID;
   private String issueType, location, description, status;

   public InfrastructureIssue(int issueID, String issueType, String location, String description, String status){
       this.issueID = issueID;
       this.issueType = issueType;
       this.location = location;
       this.description = description;
       this.status = status;
   }

   @Override
    public int getIssueID() {
        return issueID;
    }

    @Override
    public String getIssueType() {
        return issueType;
    }

    @Override
    public String getLocation() {
        return location;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String getStatus() {
        return status;
    }
}
