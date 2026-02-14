package com.quiz.dao;

import com.quiz.database.DatabaseConnection;
import com.quiz.model.User;
import java.sql.*;

/**
 * Data Access Object (DAO) for User-related database operations.
 * Handles the persistence of player data and authentication logic.
 */
public class UserDAO {

    /**
     * Registers a new user into the database.
     * * @param user The User object containing username, password, age, and role.
     * @return true if the registration was successful, false otherwise.
     */
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, password, role, age, current_level) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole());
            pstmt.setInt(4, user.getAge());
            pstmt.setString(5, user.getCurrentLevel());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Authenticates a user by checking credentials against the database.
     * * @param username The username entered in the login form.
     * @param password The password entered in the login form.
     * @return A populated User object if credentials are valid; null if authentication fails.
     */
    public User loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getInt("age"),
                        rs.getString("current_level"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}