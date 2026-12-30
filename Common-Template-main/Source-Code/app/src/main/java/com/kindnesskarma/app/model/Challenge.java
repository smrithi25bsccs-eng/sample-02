package com.kindnesskarma.app.model;

public class Challenge {
    private final String id;
    private final String title;
    private final String description;
    private final String category;
    private final int karmaPoints;
    private boolean completed;

    public Challenge(String id, String title, String description, String category, int karmaPoints, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.karmaPoints = karmaPoints;
        this.completed = completed;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getKarmaPoints() { return karmaPoints; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
