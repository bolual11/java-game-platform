package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/*
 * Represents a single match between players.
 * Records game type, participating players, start/end time, and final results.
 */
public class Match {
    private final String matchID = UUID.randomUUID().toString();
    private final GameType gameType;
    private final List<UserProfile> players;
    private volatile Instant startTime;
    private volatile Instant endTime;
    private volatile Map<UserProfile, MatchResult> results;

    public Match(GameType gameType, List<UserProfile> players){
        this.gameType = gameType;
        // Copy of list keeps references to the same User objects while keeping it immutable
        this.players = List.copyOf(players);
        this.startTime = Instant.now();
    }

    public String getMatchID() {
        return matchID;
    }

    public GameType getGameType() {
        return gameType;
    }

    public List<UserProfile> getPlayers() {
        return players;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public Map<UserProfile, MatchResult> getResults() {
        return results == null ? Map.of() : results;
    }

    // Ends the match and records players results.
    public synchronized void end(Map<UserProfile, MatchResult> results){
        // Prevent match from ending more than once
        if (this.endTime != null) return;

        // Ensures all result entries belong to players in the match.
        if(!players.containsAll(results.keySet())){
            throw new IllegalArgumentException("Results contain users not in this match");
        }

        this.endTime = Instant.now();
        this.results = Map.copyOf(results);

        for (Map.Entry<UserProfile, MatchResult> entry : this.results.entrySet()){
            UserProfile user = entry.getKey();
            MatchResult result = entry.getValue();

            switch (result){
                case WIN -> user.recordWin(gameType);
                case LOSS -> user.recordLoss(gameType);
                case DRAW -> user.recordDraw(gameType);
            }
        }
    }
}