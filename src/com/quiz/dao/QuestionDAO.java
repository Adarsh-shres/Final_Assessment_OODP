package com.quiz.dao;

import com.quiz.model.Question;
import com.quiz.database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing Quiz Questions in the database.
 * This class handles all CRUD operations (Create, Read, Update, Delete) 
 * for the 'questions' table.
 */
public class QuestionDAO {

    /**
     * Adds a new question to the database.
     * * @param q The Question object containing text, options, answer, and level.
     * @return true if the question was successfully inserted, false otherwise.
     */
    public boolean addQuestion(Question q) {
        String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer, difficulty_level) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, q.getText());
            pstmt.setString(2, q.getOptions()[0]);
            pstmt.setString(3, q.getOptions()[1]);
            pstmt.setString(4, q.getOptions()[2]);
            pstmt.setString(5, q.getOptions()[3]);
            pstmt.setString(6, q.getCorrectAnswer());
            pstmt.setString(7, q.getDifficulty());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes a question from the database based on its unique ID.
     * * @param id The unique ID of the question to be deleted.
     * @return true if a row was deleted, false otherwise.
     */
    public boolean deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates an existing question in the database.
     * * @param q The Question object containing the updated information and existing ID.
     * @return true if the update was successful, false otherwise.
     */
    public boolean updateQuestion(Question q) {
        String sql = "UPDATE questions SET question_text=?, option_a=?, option_b=?, option_c=?, option_d=?, correct_answer=?, difficulty_level=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, q.getText());
            pstmt.setString(2, q.getOptions()[0]);
            pstmt.setString(3, q.getOptions()[1]);
            pstmt.setString(4, q.getOptions()[2]);
            pstmt.setString(5, q.getOptions()[3]);
            pstmt.setString(6, q.getCorrectAnswer());
            pstmt.setString(7, q.getDifficulty());
            pstmt.setInt(8, q.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves a list of questions filtered by their difficulty level.
     * * @param level The difficulty level (e.g., Beginner, Intermediate, Advanced).
     * @return A List of Question objects matching the specified level.
     */
    public List<Question> getQuestionsByLevel(String level) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE difficulty_level = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, level);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String[] options = { rs.getString("option_a"), rs.getString("option_b"), rs.getString("option_c"),
                        rs.getString("option_d") };
                list.add(new Question(
                        rs.getInt("id"),
                        rs.getString("question_text"),
                        options,
                        rs.getString("correct_answer"),
                        rs.getString("difficulty_level")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Retrieves all questions currently stored in the database.
     * * @return A List of all Question objects found in the 'questions' table.
     */
    public List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String[] options = { rs.getString("option_a"), rs.getString("option_b"), rs.getString("option_c"),
                        rs.getString("option_d") };
                list.add(new Question(
                        rs.getInt("id"),
                        rs.getString("question_text"),
                        options,
                        rs.getString("correct_answer"),
                        rs.getString("difficulty_level")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}