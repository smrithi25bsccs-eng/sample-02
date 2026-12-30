package com.kindnesskarma.app.model;

public class ActivityLog {
    private final String title;
    private final String description;
    private final String category;
    private final int karmaEarned;
    private final String timestamp;

    public ActivityLog(String title, String description, String category, int karmaEarned, String timestamp) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.karmaEarned = karmaEarned;
        this.timestamp = timestamp;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getKarmaEarned() { return karmaEarned; }
    public String getTimestamp() { return timestamp; }
}
