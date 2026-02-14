package com.quiz.model;

public class Question {
    private int id;
    private String text;
    private String[] options;
    private String correctAnswer;
    private String difficulty;

    public Question(int id, String text, String[] options, String correctAnswer, String difficulty) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getDifficulty() {
        return difficulty;
    }
}