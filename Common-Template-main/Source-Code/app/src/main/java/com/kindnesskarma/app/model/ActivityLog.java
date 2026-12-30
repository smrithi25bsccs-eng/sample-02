package com.kindnesskarma.app.model;

public class ActivityLog {
    private final String title;
    private final String description;
    private final String category;
    private final int karmaEarned;
    private final String timestamp;
    private final String photoUri;
    private final String location;

    public ActivityLog(String title, String description, String category, int karmaEarned, String timestamp, String photoUri) {
        this(title, description, category, karmaEarned, timestamp, photoUri, "");
    }

    public ActivityLog(String title, String description, String category, int karmaEarned, String timestamp, String photoUri, String location) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.karmaEarned = karmaEarned;
        this.timestamp = timestamp;
        this.photoUri = photoUri;
        this.location = location;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getKarmaEarned() { return karmaEarned; }
    public String getTimestamp() { return timestamp; }
    public String getPhotoUri() { return photoUri; }
    public String getLocation() { return location; }
}
