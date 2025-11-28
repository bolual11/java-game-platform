package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.util.List;
import java.util.Optional;

/*
 * Coordinates matchmaking for specific game type.
 * Listens to queue size changes, switching between strategies.
 * Attempt to make a match.
 */
public class MatchmakingManager implements QueueSizeListener{
    private final GameType gameType;
    private final MatchQueue queue;
    private volatile MatchMakerStrategy strategy;
    private final int minThreshold;
    private final int strictThreshold;

    public MatchmakingManager(GameType gameType, MatchQueue queue, int strictThreshold,  int minThreshold) {
        this.gameType = gameType;
        this.queue = queue;
        strategy = new LooseMatchMaking(gameType);
        this.strictThreshold = strictThreshold;
        this.minThreshold = minThreshold;

        // Subscribe manager to queue for size updates
        this.queue.addListener(this);
    }

    public GameType getGameType() {
        return gameType;
    }

    public MatchMakerStrategy getStrategy() {
        return strategy;
    }

    // Updates the current matchmaking strategy
    public void setStrategy(MatchMakerStrategy strategy) {
        this.strategy = strategy;
    }

    // Called when changes in queue size, switching strategies as needed
    @Override
    public void onQueueSizeChanged(int size) {
        MatchMakerStrategy desired;
        if(size >= strictThreshold){
            desired = new StrictMatchMaking(gameType);
        }else{
            desired = new LooseMatchMaking(gameType);
        }
        setStrategy(desired);
    }

    /*
     * Attempts to find and create a match immediately.
     * Only runs if the minimum threshold is met.
     * The current strategy can find a valid pair
     * Empty Optional returned if not valid match up found.
     */
    public Optional<Match> findMatchNow(){
        List<UserProfile> snapshot = queue.snapshot();

        if(snapshot.size() < minThreshold){
            return Optional.empty();
        }

        Optional<List<UserProfile>> maybePlayers = strategy.pickPlayersForMatch(snapshot);

        if(maybePlayers.isEmpty()){
            return Optional.empty();
        }

        List<UserProfile> chosen = maybePlayers.get();

        boolean removed = queue.removeMatchedUsers(chosen);
        if(!removed){
            return Optional.empty();
        }
        return Optional.of(new Match(gameType, chosen));
    }

    /*
     * Adds the user to queue and then attempts to form a match
     * A returned match is not guaranteed
     */
    public Optional<Match> joinAndMatch(UserProfile user){
        boolean added = queue.enqueue(user);

        if(!added){
            return Optional.empty();
        }
        return findMatchNow();
    }

    // Allows a user to leave the queue (quit matchmaking)
    public boolean leave(UserProfile user){
        return queue.remove(user);
    }
}