package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;

import java.util.List;
import java.util.Optional;

// Matchmaking strategy that allows wider skill rating differences.
public class LooseMatchMaking implements MatchMakerStrategy {

    // Maximum rating difference
    private static final int RATING_DIFF = 85;

    private final GameType gameType;

    public LooseMatchMaking(GameType gameType) {
        this.gameType = gameType;
    }

    // Attempts to find a suitable opponent for the first queued player.
    @Override
    public Optional<List<UserProfile>> pickPlayersForMatch(List<UserProfile> queuedSnapshot) {

        int size = queuedSnapshot.size();
        if(size<2)
            return Optional.empty();
        
        for(int i = 0; i < size - 1; i++) {
            UserProfile p1 = queuedSnapshot.get(i);
            
            for(int j = i + 1; j < size; j++) {
                UserProfile p2 = queuedSnapshot.get(j);
                
                if(isCompatible(p1,p2)){
                    return Optional.of(List.of(p1,p2));
                }
            }
        }
        return Optional.empty();
    }

    private boolean isCompatible(UserProfile a, UserProfile b){
        int aRating = a.getGameStats(gameType).getSkillRating();
        int bRating = b.getGameStats(gameType).getSkillRating();
        int diff = Math.abs(aRating - bRating);
        return diff <= RATING_DIFF;
    }
}
