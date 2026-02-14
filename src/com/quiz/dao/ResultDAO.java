package com.quiz.dao;

import com.quiz.database.DatabaseConnection;
import com.quiz.model.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing quiz results in the MySQL database.
 * Handles persistence of quiz scores and retrieval of result history for reporting.
 */
public class ResultDAO {

    /**
     * Saves a player's quiz performance result to the database.
     * * @param result The Result object containing player ID, score, and difficulty level.
     * @return true if the database insertion was successful, false otherwise.
     */
    public boolean saveResult(Result result) {
        String sql = "INSERT INTO results (user_id, score, total_questions, difficulty_level) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, result.getUserId());
            pstmt.setInt(2, result.getScore());
            pstmt.setInt(3, result.getTotalQuestions());
            pstmt.setString(4, result.getDifficulty());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves all results from the database, ordered by the date taken (newest first).
     * This method performs a JOIN with the 'users' table to fetch the username for each result.
     * * @return A List of all Result objects currently stored in the database.
     */
    public List<Result> getAllResults() {
        List<Result> list = new ArrayList<>();
        String sql = "SELECT r.*, u.username FROM results r JOIN users u ON r.user_id = u.id ORDER BY r.date_taken DESC";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Result res = new Result(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("score"),
                        rs.getInt("total_questions"),
                        rs.getString("difficulty_level"),
                        rs.getTimestamp("date_taken"));
                res.setUsername(rs.getString("username"));
                list.add(res);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}