package com.bootcamp.projectpbo.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {
    private static Connection connection; 
    
    public static Connection getConnection() {
        if (connection == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/bootcamp";
                String user = "root";
                String pw = "";

                connection = DriverManager.getConnection(url, user, pw);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return connection;
    }
}
