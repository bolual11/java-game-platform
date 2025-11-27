package gameplatform.profile_and_authentication;

import java.time.LocalDateTime;

/*
*  Tracks statistics for a specific game type
*  Each user has multiple GameStats objects (one per game)
* */
public class GameStats {
    private final String gameType;
    private int gamesPlayed;
    private int wins;
    private int losses;
    private int draws;
    private int skillRating;
    private LocalDateTime lastPlayedAt;
    private static final int DEFAULT_RATING = 1000;

    /*
    *  Creates new game stats for a specific game type
    * */
    public GameStats(String gameType) {
        if (gameType == null || gameType.trim().isEmpty()) {
            throw new IllegalArgumentException("Game type cannot be null or empty");
        }

        this.gameType = gameType.trim();
        this.gamesPlayed = 0;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.skillRating = DEFAULT_RATING;
        this.lastPlayedAt = null;
    }

    /*
    *  Records a win for this game type
    * */
    public void recordWin() {
        this.wins++;
        this.gamesPlayed++;
        this.skillRating += 25;
        this.lastPlayedAt = LocalDateTime.now();
    }

    /*
    *  Records a loss for this game type
    * */
    public void recordLoss() {
        this.losses++;
        this.gamesPlayed++;
        this.skillRating = Math.max(0, this.skillRating - 20);
        this.lastPlayedAt = LocalDateTime.now();
    }

    /*
     *  Records a draw for this game type
     * */
    public void recordDraw() {
        this.draws++;
        this.gamesPlayed++;
        this.lastPlayedAt = LocalDateTime.now();
    }

    /*
    *  Calculates win rate as percentage
    * */
    public double getWinRate() {
        if (gamesPlayed == 0) return 0.0;
        return (wins * 100.0) / gamesPlayed;
    }

    public String getGameType() {
        return gameType;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getDraws() {
        return draws;
    }

    public int getSkillRating() {
        return skillRating;
    }

    public LocalDateTime getLastPlayedAt() {
        return lastPlayedAt;
    }

    /*
    *  Sets skills rating
    * */
    public void setSkillRating(int rating) {
        this.skillRating = Math.max(0, rating);
    }

    @Override
    public String toString() {
        return String.format("GameStats[%s, played=%d, wins=%d, rating=%d]",
                gameType, gamesPlayed, wins, skillRating);
    }
}
