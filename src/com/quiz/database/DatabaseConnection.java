package com.quiz.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to manage JDBC connections to the MySQL database.
 * Provides a centralized point for establishing communication with the 'QuizDB' schema.
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/QuizDB";
    private static final String USER = "root"; 
    private static final String PASSWORD = "";

    /**
     * Attempts to establish a connection to the MySQL database.
     * Loads the MySQL JDBC driver and uses the defined credentials.
     * * @return A valid {@link Connection} object.
     * @throws SQLException If the connection fails or the driver is missing.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load the driver for compatibility with older environments
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found.", e);
        }
    }
}