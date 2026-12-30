package com.kindnesskarma.app.model;

public class CommunityPin {
    private final String title;
    private final String neighborhood;
    private final String description;
    private final String category;
    private final int karmaPoints;
    private final float xPercent;
    private final float yPercent;

    public CommunityPin(String title, String neighborhood, String description, String category, int karmaPoints, float xPercent, float yPercent) {
        this.title = title;
        this.neighborhood = neighborhood;
        this.description = description;
        this.category = category;
        this.karmaPoints = karmaPoints;
        this.xPercent = xPercent;
        this.yPercent = yPercent;
    }

    public String getTitle() { return title; }
    public String getNeighborhood() { return neighborhood; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getKarmaPoints() { return karmaPoints; }
    public float getXPercent() { return xPercent; }
    public float getYPercent() { return yPercent; }
}
