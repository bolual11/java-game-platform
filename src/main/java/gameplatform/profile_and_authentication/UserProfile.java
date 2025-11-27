package gameplatform.profile_and_authentication;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/*
*  Represents a user's profile with both profile information and game statistics
*  This is the profile shown to other users
* */
public class UserProfile {
    private final String profileId;
    private final User user;
    private String displayName;
    private String bio;
    private int totalGamesPlayed;
    private int totalWins;
    private int totalLosses;
    private final Map<String, GameStats> gameStatsMap;
    private final LocalDateTime profileCreatedAt;
    private boolean isPublic;

    /*
    *  Creates a new user profile
    * */
    public UserProfile(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        this.profileId = "PROFILE-" + user.getUserId();
        this.user = user;
        this.displayName = user.getUsername();
        this.bio = "";
        this.totalGamesPlayed = 0;
        this.totalWins = 0;
        this.totalLosses = 0;
        this.gameStatsMap = new HashMap<>();
        this.profileCreatedAt = LocalDateTime.now();
        this.isPublic = true;

        user.setProfile(this); // Establishes User <-> UserProfile
    }

    public boolean setDisplayName(String displayName) {
        if (displayName == null || displayName.trim().length() < 3 || displayName.trim().length() > 30) {
            return false;
        }

        this.displayName = displayName.trim();
        return true;
    }

    public boolean setBio(String bio) {
        if (bio == null || bio.trim().length() > 500) {
            return false;
        }
        this.bio = bio;
        return true;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    /*
    *  Records a win for a specific game type
    *  Updates overall stats and game-specific stats
    * */
    public void recordWin(String gameType){
        this.totalWins += 1;
        this.totalGamesPlayed += 1;
        getOrCreateGameStats(gameType).recordWin();
    }

    /*
     *  Records a loss for a specific game type
     *  Updates overall stats and game-specific stats
     * */
    public void recordLoss(String gameType){
        this.totalLosses += 1;
        this.totalGamesPlayed += 1;
        getOrCreateGameStats(gameType).recordLoss();
    }

    /*
     *  Records a draw for a specific game type
     *  Updates overall stats and game-specific stats
     * */
    public void recordDraw(String gameType){
        this.totalGamesPlayed += 1;
        getOrCreateGameStats(gameType).recordDraw();
    }

    /*
    *  Gets or creates game stats for a specific game type
    * */
    private GameStats getOrCreateGameStats(String gameType) {
        if (gameType == null || gameType.trim().isEmpty()) {
            throw new IllegalArgumentException("Game type cannot be null or empty");
        }

        String key = gameType.trim().toUpperCase();
        return gameStatsMap.computeIfAbsent(key, k -> new GameStats(gameType));
    }

    /*
    *  Gets stats for a specific game type
    * */
    public GameStats getGameStats(String gameType){
        if (gameType == null) {
            return null;
        }

        return gameStatsMap.get(gameType.trim().toUpperCase());
    }

    /*
    *  Gets all game types the user has played
    * */
    public Map<String, GameStats> getAllGameStats() {
        return new HashMap<>(gameStatsMap);
    }

    /*
    *  Checks if user has played a specific game type
    * */
    public boolean hasPlayedGame(String gameType) {
        GameStats stats = getGameStats(gameType);
        return stats != null && stats.getGamesPlayed() > 0;
    }

    /*
    *  Calculates overall win rate across all games
    * */
    public double getOverallWinRate(){
        if (totalGamesPlayed == 0) {
            return 0.0;
        }
        return (totalWins * 100.0) / totalGamesPlayed;
    }

    public String getProfileId() {
        return profileId;
    }

    public User getUser() {
        return user;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getBio() {
        return bio;
    }

    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public int getTotalWins() {
        return totalWins;
    }

    public int getTotalLosses() {
        return totalLosses;
    }

    public LocalDateTime getProfileCreatedAt() {
        return profileCreatedAt;
    }

    public boolean isPublic() {
        return isPublic;
    }

    @Override
    public String toString() {
        return String.format("UserProfile[%s, games=%d, wins=%d, winRate=%.1f%%]",
                displayName, totalGamesPlayed, totalWins, getOverallWinRate());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserProfile profile = (UserProfile) obj;
        return profileId.equals(profile.profileId);
    }

    @Override
    public int hashCode() {
        return profileId.hashCode();
    }
}
