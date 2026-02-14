package com.quiz.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "QuizDB";
    private static final String USER = "root";
    private static final String PASS = "";

    public static void setupDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            System.out.println("Database " + DB_NAME + " checked/created.");

            try (Connection dbConn = DriverManager.getConnection(DB_URL + DB_NAME, USER, PASS);
                    Statement dbStmt = dbConn.createStatement()) {

                String createUsers = "CREATE TABLE IF NOT EXISTS users ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "username VARCHAR(50) UNIQUE NOT NULL, "
                        + "password VARCHAR(255) NOT NULL, "
                        + "role VARCHAR(20) NOT NULL DEFAULT 'PLAYER', "
                        + "age INT, "
                        + "current_level VARCHAR(20)"
                        + ")";
                dbStmt.executeUpdate(createUsers);
                System.out.println("Table 'users' checked/created.");

                String createQuestions = "CREATE TABLE IF NOT EXISTS questions ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "question_text TEXT NOT NULL, "
                        + "option_a VARCHAR(255) NOT NULL, "
                        + "option_b VARCHAR(255) NOT NULL, "
                        + "option_c VARCHAR(255) NOT NULL, "
                        + "option_d VARCHAR(255) NOT NULL, "
                        + "correct_answer VARCHAR(1) NOT NULL, "
                        + "difficulty_level VARCHAR(20) NOT NULL"
                        + ")";
                dbStmt.executeUpdate(createQuestions);
                System.out.println("Table 'questions' checked/created.");

                String createResults = "CREATE TABLE IF NOT EXISTS results ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "user_id INT, "
                        + "score INT, "
                        + "total_questions INT, "
                        + "difficulty_level VARCHAR(20), "
                        + "date_taken TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                        + "FOREIGN KEY (user_id) REFERENCES users(id)"
                        + ")";
                dbStmt.executeUpdate(createResults);
                System.out.println("Table 'results' checked/created.");

                String adminCheck = "INSERT IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'ADMIN')";
                dbStmt.executeUpdate(adminCheck);
                System.out.println("Default admin user checked/created.");

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        setupDatabase();
    }
}
