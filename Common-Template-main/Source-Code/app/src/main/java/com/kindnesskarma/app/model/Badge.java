package com.kindnesskarma.app.model;

public class Badge {
    private final String title;
    private final String description;
    private final boolean unlocked;
    private final String requirement;

    public Badge(String title, String description, boolean unlocked, String requirement) {
        this.title = title;
        this.description = description;
        this.unlocked = unlocked;
        this.requirement = requirement;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isUnlocked() { return unlocked; }
    public String getRequirement() { return requirement; }
}
