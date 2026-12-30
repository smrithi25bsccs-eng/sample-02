package com.kindnesskarma.app.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.kindnesskarma.app.model.ActivityLog;
import com.kindnesskarma.app.model.Badge;
import com.kindnesskarma.app.model.Challenge;
import com.kindnesskarma.app.model.CommunityPin;
import com.kindnesskarma.app.model.LeaderboardEntry;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class KarmaManager {
    private static final String PREFS_NAME = "kindness_karma_prefs";
    private static final String KEY_KARMA = "total_karma";
    private static final String KEY_STREAK = "daily_streak";
    private static final String KEY_COMPLETED_IDS = "completed_ids";
    private static final String KEY_ACTIVITY_LOGS = "activity_logs";
    private static final String KEY_ONBOARDING_DONE = "onboarding_done";
    private static final String KEY_LOGGED_IN = "logged_in";
    private static final String KEY_USER_IDENTITY = "user_identity";
    private static final String KEY_LAST_ACTIVE_DATE = "last_active_date";
    private static final String KEY_ACTIVE_DATES = "active_dates";

    private static KarmaManager instance;
    private final SharedPreferences prefs;

    private KarmaManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized KarmaManager getInstance(Context context) {
        if (instance == null) {
            instance = new KarmaManager(context);
        }
        return instance;
    }

    public boolean isOnboardingCompleted() {
        return prefs.getBoolean(KEY_ONBOARDING_DONE, false);
    }

    public void setOnboardingCompleted(boolean completed) {
        prefs.edit().putBoolean(KEY_ONBOARDING_DONE, completed).apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }

    public void setLoggedIn(boolean loggedIn, String identity) {
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, loggedIn)
                .putString(KEY_USER_IDENTITY, identity)
                .apply();
    }

    public String getUserIdentity() {
        return prefs.getString(KEY_USER_IDENTITY, "Kindness Member");
    }

    public void logout() {
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, false)
                .remove(KEY_USER_IDENTITY)
                .apply();
    }

    public int getTotalKarma() {
        return prefs.getInt(KEY_KARMA, 120);
    }

    public int getDailyStreak() {
        return prefs.getInt(KEY_STREAK, 3);
    }

    public String getRankTitle() {
        int karma = getTotalKarma();
        if (karma >= 1000) return "Legend";
        if (karma >= 500) return "Hero";
        if (karma >= 250) return "Champion";
        if (karma >= 100) return "Explorer";
        return "Beginner";
    }

    public List<Challenge> getDailyChallenges() {
        Set<String> completed = prefs.getStringSet(KEY_COMPLETED_IDS, new HashSet<>());
        List<Challenge> pool = new ArrayList<>();
        pool.add(new Challenge("c1", "Help a Neighbor", "Offer to carry groceries or check in on a neighbor.", "Helping People", 30,
                "1. Knock or message a neighbor.\n2. Offer help with groceries, mail, or a quick errand.\n3. Share a warm smile.",
                "Easy", "10 mins", completed.contains("c1")));
        pool.add(new Challenge("c2", "Neighborhood Litter Pick", "Pick up 5 pieces of litter during your daily walk.", "Environment", 50,
                "1. Bring a small bag and gloves on your walk.\n2. Collect at least 5 pieces of litter.\n3. Dispose of them in a recycling or trash bin.",
                "Medium", "20 mins", completed.contains("c2")));
        pool.add(new Challenge("c3", "Feed or Care for Animals", "Leave fresh water for stray animals or donate pet food.", "Animal Care", 30,
                "1. Place a clean bowl of fresh water in a shaded spot.\n2. Or drop off a small bag of pet food at a local shelter.",
                "Easy", "10 mins", completed.contains("c3")));
        pool.add(new Challenge("c4", "Call or Help Family", "Help a family member with a chore or call to check in.", "Family", 55,
                "1. Call a parent, sibling, or relative.\n2. Ask how their day is going and listen attentively.\n3. Help with a household chore.",
                "Medium", "25 mins", completed.contains("c4")));
        pool.add(new Challenge("c5", "Community Shelter Volunteer", "Volunteer an hour at a local food bank, shelter, or community drive.", "Community Service", 90,
                "1. Find a nearby community center or food bank.\n2. Dedicate 1 hour to sorting, packing, or assisting neighbors.",
                "Hard", "60 mins", completed.contains("c5")));

        int dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR);
        int featuredIndex = dayOfYear % pool.size();
        List<Challenge> ordered = new ArrayList<>();
        ordered.add(pool.get(featuredIndex));
        for (int i = 0; i < pool.size(); i++) {
            if (i != featuredIndex) {
                ordered.add(pool.get(i));
            }
        }
        ordered.add(new Challenge("s1", "Organize a Neighborhood Swap", "Special Milestone: Host a book or clothing swap for neighbors.", "Community Service", 100,
                "1. Pick a date and invite neighbors.\n2. Set up a table for books, clothes, or toys.",
                "Medium", "45 mins", 150, completed.contains("s1")));
        ordered.add(new Challenge("s2", "Lead a Park Restoration", "Special Milestone: Gather 3 friends to clean and plant in a local park.", "Environment", 150,
                "1. Coordinate with 2-3 friends.\n2. Spend an hour cleaning or planting.",
                "Hard", "90 mins", 300, completed.contains("s2")));
        return ordered;
    }

    public Challenge generateRandomChallenge(String preferredCategory) {
        List<Challenge> randomPool = new ArrayList<>();
        randomPool.add(new Challenge("r1", "Leave a Kind Note", "Leave an encouraging sticky note on a coworker's or family member's desk.", "Helping People", 25,
                "1. Grab a sticky note or small card.\n2. Write a genuine, uplifting message.\n3. Place it where they will find it.",
                "Easy", "5 mins", false));
        randomPool.add(new Challenge("r2", "Reusable Bag Day", "Use only reusable bags and bottles for the entire day.", "Environment", 30,
                "1. Pack a reusable tote and water bottle before heading out.\n2. Decline single-use plastic bags or cups.",
                "Easy", "All day", false));
        randomPool.add(new Challenge("r3", "Walk a Shelter Dog", "Offer to walk a neighbor's dog or volunteer at an animal shelter.", "Animal Care", 45,
                "1. Check with a neighbor or local shelter.\n2. Spend 20–30 minutes walking or playing with a pet.",
                "Medium", "30 mins", false));
        randomPool.add(new Challenge("r4", "Cook a Family Treat", "Prepare a favorite snack or tea for someone in your household.", "Family", 30,
                "1. Ask what they'd enjoy.\n2. Prepare and serve it with a smile.",
                "Easy", "15 mins", false));
        randomPool.add(new Challenge("r5", "Donate Unused Books", "Gather 2-3 books you've finished and place them in a Little Free Library.", "Community Service", 40,
                "1. Pick 2-3 books in good condition.\n2. Drop them off at a neighborhood book box or library.",
                "Easy", "15 mins", false));

        Set<String> recentTitles = new HashSet<>();
        for (ActivityLog log : getActivityLogs()) {
            recentTitles.add(log.getTitle());
        }

        List<Challenge> candidates = new ArrayList<>();
        for (Challenge c : randomPool) {
            boolean matchesPref = "All".equals(preferredCategory) || preferredCategory.equals(c.getCategory());
            if (matchesPref && !recentTitles.contains(c.getTitle())) {
                candidates.add(c);
            }
        }
        if (candidates.isEmpty()) {
            candidates = randomPool;
        }
        int idx = new java.util.Random().nextInt(candidates.size());
        return candidates.get(idx);
    }

    public String completeChallenge(Challenge challenge) {
        if (challenge.isCompleted()) return null;
        Set<String> completed = new HashSet<>(prefs.getStringSet(KEY_COMPLETED_IDS, new HashSet<>()));
        completed.add(challenge.getId());

        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String lastDate = prefs.getString(KEY_LAST_ACTIVE_DATE, "");
        int newStreak = getDailyStreak();
        int milestoneBonus = 0;
        String milestoneMsg = null;

        if (!today.equals(lastDate)) {
            newStreak += 1;
            if (newStreak == 3) {
                milestoneBonus = 25;
                milestoneMsg = "3-Day Streak Milestone! +25 Bonus Karma";
            } else if (newStreak == 7) {
                milestoneBonus = 50;
                milestoneMsg = "7-Day Streak Milestone! +50 Bonus Karma";
            } else if (newStreak == 14) {
                milestoneBonus = 100;
                milestoneMsg = "14-Day Streak Milestone! +100 Bonus Karma";
            } else if (newStreak == 30) {
                milestoneBonus = 250;
                milestoneMsg = "30-Day Streak Milestone! +250 Bonus Karma";
            }
        }

        int newKarma = getTotalKarma() + challenge.getKarmaPoints() + milestoneBonus;

        prefs.edit()
                .putStringSet(KEY_COMPLETED_IDS, completed)
                .putInt(KEY_KARMA, newKarma)
                .putInt(KEY_STREAK, newStreak)
                .putString(KEY_LAST_ACTIVE_DATE, today)
                .apply();

        addActivityLog(challenge.getTitle(), challenge.getDescription(), challenge.getCategory(), challenge.getKarmaPoints(), null, null, "");
        recordActiveDate(today);
        return milestoneMsg;
    }

    public void logCustomKindness(String title, String description, String category, int karmaPoints, String customDate, String photoUri) {
        logCustomKindness(title, description, category, karmaPoints, customDate, photoUri, "");
    }

    public void logCustomKindness(String title, String description, String category, int karmaPoints, String customDate, String photoUri, String location) {
        int newKarma = getTotalKarma() + karmaPoints;
        prefs.edit().putInt(KEY_KARMA, newKarma).apply();
        addActivityLog(title, description, category, karmaPoints, customDate, photoUri, location);
        String isoDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        recordActiveDate(isoDate);
    }

    private void recordActiveDate(String isoDate) {
        Set<String> dates = new HashSet<>(getActiveDates());
        dates.add(isoDate);
        prefs.edit().putStringSet(KEY_ACTIVE_DATES, dates).apply();
    }

    public Set<String> getActiveDates() {
        Set<String> stored = prefs.getStringSet(KEY_ACTIVE_DATES, null);
        if (stored != null) {
            return stored;
        }
        Set<String> defaults = new HashSet<>();
        java.util.Calendar cal = java.util.Calendar.getInstance();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        cal.add(java.util.Calendar.DAY_OF_MONTH, -1);
        defaults.add(fmt.format(cal.getTime()));
        cal.add(java.util.Calendar.DAY_OF_MONTH, -2);
        defaults.add(fmt.format(cal.getTime()));
        cal.add(java.util.Calendar.DAY_OF_MONTH, -1);
        defaults.add(fmt.format(cal.getTime()));
        return defaults;
    }

    private void addActivityLog(String title, String description, String category, int karmaEarned, String customDate, String photoUri, String location) {
        List<ActivityLog> logs = getActivityLogs();
        String timestamp = (customDate != null && !customDate.isEmpty())
                ? customDate
                : new SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(new Date());
        logs.add(0, new ActivityLog(title, description, category, karmaEarned, timestamp, photoUri, location));

        JSONArray array = new JSONArray();
        for (ActivityLog log : logs) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("title", log.getTitle());
                obj.put("desc", log.getDescription());
                obj.put("category", log.getCategory());
                obj.put("karma", log.getKarmaEarned());
                obj.put("time", log.getTimestamp());
                obj.put("photo", log.getPhotoUri() != null ? log.getPhotoUri() : "");
                obj.put("location", log.getLocation() != null ? log.getLocation() : "");
                array.put(obj);
            } catch (JSONException ignored) {}
        }
        prefs.edit().putString(KEY_ACTIVITY_LOGS, array.toString()).apply();
    }

    public List<ActivityLog> getActivityLogs() {
        List<ActivityLog> logs = new ArrayList<>();
        String raw = prefs.getString(KEY_ACTIVITY_LOGS, null);
        if (raw == null) {
            logs.add(new ActivityLog("Helped neighbor carry groceries", "Carried two heavy bags up the stairs.", "Helping People", 30, "Yesterday, 5:40 PM", ""));
            logs.add(new ActivityLog("Donated winter coat", "Dropped off a clean coat at the shelter.", "Community Service", 50, "Dec 28, 11:15 AM", ""));
            logs.add(new ActivityLog("Planted herbs in community garden", "Added basil and mint to the shared bed.", "Environment", 40, "Dec 27, 9:30 AM", ""));
            return logs;
        }
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                logs.add(new ActivityLog(
                        obj.getString("title"),
                        obj.optString("desc", ""),
                        obj.getString("category"),
                        obj.getInt("karma"),
                        obj.getString("time"),
                        obj.optString("photo", ""),
                        obj.optString("location", "")
                ));
            }
        } catch (JSONException ignored) {}
        return logs;
    }

    public List<Badge> getBadges() {
        List<ActivityLog> logs = getActivityLogs();
        int totalKarma = getTotalKarma();
        int helpingCount = 0;
        int envCount = 0;
        int animalCount = 0;
        int communityCount = 0;

        for (ActivityLog log : logs) {
            String cat = log.getCategory();
            if ("Helping People".equals(cat)) helpingCount++;
            else if ("Environment".equals(cat)) envCount++;
            else if ("Animal Care".equals(cat)) animalCount++;
            else if ("Community Service".equals(cat)) communityCount++;
        }

        List<Badge> badges = new ArrayList<>();
        badges.add(new Badge("Kindness Starter", "Completed your first act of kindness", logs.size() >= 1, "1+ act logged"));
        badges.add(new Badge("Helping Hero", "Supported neighbors and people in need", helpingCount >= 1, "1+ Helping People act"));
        badges.add(new Badge("Nature Protector", "Cared for the planet & local greenery", envCount >= 1, "1+ Environment act"));
        badges.add(new Badge("Animal Ally", "Showed compassion to animals", animalCount >= 1, "1+ Animal Care act"));
        badges.add(new Badge("Community Pillar", "Gave back through community service", communityCount >= 1, "1+ Community Service act"));
        badges.add(new Badge("Karma Champion", "Reached 250+ total Karma points", totalKarma >= 250, "250+ Karma points"));
        return badges;
    }

    public List<CommunityPin> getCommunityPins() {
        List<CommunityPin> pins = new ArrayList<>();
        pins.add(new CommunityPin("Community Food Pantry", "United States", "140+ neighbors stocked free pantry boxes this week.", "Helping People", 85, 0.22f, 0.36f));
        pins.add(new CommunityPin("Beach & River Cleanup", "India", "Volunteers collected 45 kg of coastal plastic.", "Environment", 90, 0.68f, 0.48f));
        pins.add(new CommunityPin("Stray Animal Care", "Brazil", "Local youth fed and sheltered 28 stray dogs.", "Animal Care", 70, 0.33f, 0.66f));
        pins.add(new CommunityPin("Senior Tech Mentors", "United Kingdom", "Students taught 50+ seniors how to video call family.", "Community Service", 75, 0.48f, 0.28f));
        pins.add(new CommunityPin("Tree Planting Drive", "Kenya", "300 native saplings planted along school grounds.", "Environment", 110, 0.56f, 0.56f));
        pins.add(new CommunityPin("Neighborhood Meal Share", "Japan", "Warm bento meals shared with elderly residents.", "Helping People", 80, 0.82f, 0.38f));
        return pins;
    }

    public List<LeaderboardEntry> getLeaderboard(String scope) {
        int myKarma = getTotalKarma();
        int myActs = getActivityLogs().size();
        List<LeaderboardEntry> list = new ArrayList<>();
        if ("Country".equals(scope)) {
            list.add(new LeaderboardEntry(1, "Aarav Patel", "India", 28, 640, false));
            list.add(new LeaderboardEntry(2, "Meera Nair", "India", 22, 490, false));
            list.add(new LeaderboardEntry(3, "You", "India", myActs, myKarma, true));
            list.add(new LeaderboardEntry(4, "Rohan Verma", "India", 9, 180, false));
        } else if ("Friends".equals(scope)) {
            list.add(new LeaderboardEntry(1, "Maya Lin", "Friends", 19, 410, false));
            list.add(new LeaderboardEntry(2, "You", "Friends", myActs, myKarma, true));
            list.add(new LeaderboardEntry(3, "Liam Brooks", "Friends", 11, 220, false));
            list.add(new LeaderboardEntry(4, "Sofia Gomez", "Friends", 7, 145, false));
        } else {
            list.add(new LeaderboardEntry(1, "Elena Rostova", "Global", 45, 1120, false));
            list.add(new LeaderboardEntry(2, "Kenji Sato", "Japan", 38, 890, false));
            list.add(new LeaderboardEntry(3, "Aarav Patel", "India", 28, 640, false));
            list.add(new LeaderboardEntry(4, "You", "Global", myActs, myKarma, true));
        }
        return list;
    }
}
