package com.example.ecohero;

public class Challenge {
    private String id;
    private String title;
    private String description;
    private int points;
    private String category;
    private boolean completed;

    public Challenge(String id, String title, String description, int points, String category) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.points = points;
        this.category = category;
        this.completed = false;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getPoints() { return points; }
    public String getCategory() { return category; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}