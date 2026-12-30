package com.kindnesskarma.app.model;

public class Challenge {
    private final String id;
    private final String title;
    private final String description;
    private final String category;
    private final int karmaPoints;
    private final String instructions;
    private final String difficulty;
    private final String estimatedTime;
    private final int requiredKarma;
    private boolean completed;

    public Challenge(String id, String title, String description, String category, int karmaPoints, String instructions, String difficulty, String estimatedTime, boolean completed) {
        this(id, title, description, category, karmaPoints, instructions, difficulty, estimatedTime, 0, completed);
    }

    public Challenge(String id, String title, String description, String category, int karmaPoints, String instructions, String difficulty, String estimatedTime, int requiredKarma, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.karmaPoints = karmaPoints;
        this.instructions = instructions;
        this.difficulty = difficulty;
        this.estimatedTime = estimatedTime;
        this.requiredKarma = requiredKarma;
        this.completed = completed;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getKarmaPoints() { return karmaPoints; }
    public String getInstructions() { return instructions; }
    public String getDifficulty() { return difficulty; }
    public String getEstimatedTime() { return estimatedTime; }
    public int getRequiredKarma() { return requiredKarma; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
