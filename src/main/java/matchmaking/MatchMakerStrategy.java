package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.util.List;
import java.util.Optional;

// Picks a set of players from the current queue snapshot to form a match.
public interface MatchMakerStrategy {
    Optional<List<UserProfile>> pickPlayersForMatch(List<UserProfile> queuedSnapshot);
}
