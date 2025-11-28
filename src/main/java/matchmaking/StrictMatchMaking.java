package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.util.List;
import java.util.Optional;

// Matchmaking strategy that has a tighter skill rating differences.
public class StrictMatchMaking implements MatchMakerStrategy {

    // Maximum rating difference
    private static final int RATING_DIFF = 35;

    private final GameType gameType;

    public StrictMatchMaking(GameType gameType) {
        this.gameType = gameType;
    }

    // Attempts to find a suitable opponent for the first queued player.
    @Override
    public Optional<List<UserProfile>> pickPlayersForMatch(List<UserProfile> queuedSnapshot) {

        if (queuedSnapshot.isEmpty()) {
            return Optional.empty();
        }

        UserProfile target = queuedSnapshot.getFirst();
        int targetRating = target.getGameStats(gameType).getSkillRating();

        return queuedSnapshot.stream()
                .skip(1)
                .filter(other ->{
                    int otherRating = other.getGameStats(gameType).getSkillRating();
                    return Math.abs(targetRating - otherRating) <= RATING_DIFF;
                })
                .findFirst()
                .map(partner -> List.of(target, partner));
    }
}