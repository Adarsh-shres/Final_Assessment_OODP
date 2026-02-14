package com.quiz.model;

public class User {
    private int id;
    private String username;
    private String password;
    private String role;
    private int age;
    private String currentLevel;

    public User(String username, String password, String role, int age, String currentLevel) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.age = age;
        this.currentLevel = currentLevel;
    }

    public User(int id, String username, String password, String role, int age, String currentLevel) {
        this(username, password, role, age, currentLevel);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public int getAge() {
        return age;
    }

    public String getCurrentLevel() {
        return currentLevel;
    }
}