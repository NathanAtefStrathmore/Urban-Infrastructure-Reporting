/*
    The single gateway between the entire application and the PostgreSQL database. Every other class that needs to run SQL calls this class first to obtain a live Connection object. It stores the database credentials and URL in one place, meaning if the database host, port, or password ever changes, only this file needs to be updated.
    Responsibilities
    Store the JDBC connection URL, database username, and password as private constants.
    Expose a single static getConnection() method that any class can call without needing to instantiate DBConnection.
    Use DriverManager.getConnection() internally to open and return a live database connection.
    Catch any SQLException that occurs during connection and return null so calling code can handle the failure gracefully.
    Act as the only class in the project that knows the database credentials — all other classes remain decoupled from connection details.
    */

package classes;

import java.sql.*;

public class DBConnection implements interfaces.DBConnection {
    Connection con;

    @Override
    public Connection getConnection(){
        try{
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded successfully");

        } catch (ClassNotFoundException classNotFoundException){
            System.out.println("Driver loading failed" + classNotFoundException.getMessage());
        }

        String url = "jdbc:postgresql://localhost:5432/urban_infrastructure";
        String user = "postgres";
        String password = "postgres";

        try {
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection establishment failed successfully");
        }  catch (SQLException sqlException){
            System.out.println("Connection failed:" + sqlException.getMessage());
        }

        return con;
    }

    public static void main(String[] args) {
        DBConnection connection = new DBConnection();
        connection.getConnection();
    }
}
