package com.example.ecohero;

public class User {
    private String name;
    private int totalPoints;
    private int level;
    private int challengesCompleted;

    public User(String name) {
        this.name = name;
        this.totalPoints = 0;
        this.level = 1;
        this.challengesCompleted = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getTotalPoints() { return totalPoints; }
    public int getLevel() { return level; }
    public int getChallengesCompleted() { return challengesCompleted; }
    // Setters（新增）
    public void setName(String name) { this.name = name; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }
    public void setLevel(int level) { this.level = level; }
    public void setChallengesCompleted(int challengesCompleted) {
        this.challengesCompleted = challengesCompleted;
    }
    public void addPoints(int points) {
        this.totalPoints += points;
        this.challengesCompleted++;
        this.level = totalPoints / 100 + 1; // 每100点升一级
    }
}