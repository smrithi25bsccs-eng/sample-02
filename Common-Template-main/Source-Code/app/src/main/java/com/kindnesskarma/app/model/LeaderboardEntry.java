package com.kindnesskarma.app.model;

public class LeaderboardEntry {
    private final int rank;
    private final String name;
    private final String country;
    private final int actsCount;
    private final int karmaPoints;
    private final boolean isCurrentUser;

    public LeaderboardEntry(int rank, String name, String country, int actsCount, int karmaPoints, boolean isCurrentUser) {
        this.rank = rank;
        this.name = name;
        this.country = country;
        this.actsCount = actsCount;
        this.karmaPoints = karmaPoints;
        this.isCurrentUser = isCurrentUser;
    }

    public int getRank() { return rank; }
    public String getName() { return name; }
    public String getCountry() { return country; }
    public int getActsCount() { return actsCount; }
    public int getKarmaPoints() { return karmaPoints; }
    public boolean isCurrentUser() { return isCurrentUser; }
}
