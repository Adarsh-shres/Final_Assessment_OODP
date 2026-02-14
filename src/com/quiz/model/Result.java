package com.quiz.model;

import java.sql.Timestamp;

public class Result {
    private int id;
    private int userId;
    private String username;
    private int score;
    private int totalQuestions;
    private String difficulty;
    private Timestamp dateTaken;

    public Result(int id, int userId, int score, int totalQuestions, String difficulty, Timestamp dateTaken) {
        this.id = id;
        this.userId = userId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.difficulty = difficulty;
        this.dateTaken = dateTaken;
    }

    public Result(int userId, int score, int totalQuestions, String difficulty) {
        this.userId = userId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.difficulty = difficulty;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public Timestamp getDateTaken() {
        return dateTaken;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
