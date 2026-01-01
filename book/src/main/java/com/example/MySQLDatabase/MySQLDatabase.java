package com.example.MySQLDatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDatabase {

   private static final String URL = "jdbc:mysql://localhost/books";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";


    public Connection connect() {
        Connection connection = null;
        try {
           
            System.out.println("Loading MySQL JDBC Driver...");
            Class.forName(DRIVER);

        
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to MySQL database.");

        } catch (ClassNotFoundException e) {
            
           
            e.printStackTrace();
        } catch (SQLException e) {

            e.printStackTrace();
        }
        return connection;
    }

   
    public void disconnect(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
              
            } catch (SQLException e) {
               
                e.printStackTrace();
            }
        }
    }
}