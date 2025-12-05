package matchmaking;

import gameplatform.profile_and_authentication.UserProfile;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

public class MatchTest {

    @Test
    void constructorInitialState(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        List<UserProfile> players = List.of(u1,u2);

        Match match = new Match(GameType.CHESS, players);

        assertNotNull(match.getMatchID());
        assertEquals(GameType.CHESS, match.getGameType());
        assertEquals(players, match.getPlayers());
        assertNotNull(match.getStartTime());
        assertNull(match.getEndTime());
        assertEquals(Map.of(), match.getResults());
    }

    @Test
    void playerListImmutable(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        UserProfile u3 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        List<UserProfile> players = match.getPlayers();

        assertThrows(UnsupportedOperationException.class, () -> players.add(u3));
    }

    @Test
    void instanceEndState(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        List<UserProfile> players = List.of(u1,u2);

        Match match = new Match(GameType.CHESS, players);

        match.end(Map.of(u1,MatchResult.WIN,u2,MatchResult.LOSS));

        assertNotNull(match.getMatchID());
        assertEquals(GameType.CHESS, match.getGameType());
        assertEquals(players, match.getPlayers());
        assertNotNull(match.getStartTime());
        assertNotNull(match.getEndTime());
        assertEquals(Map.of(u1,MatchResult.WIN,u2,MatchResult.LOSS), match.getResults());
    }

    @Test
    void resultMapIsImmutable(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        UserProfile u3 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        Map<UserProfile, MatchResult> results = match.getResults();

        assertThrows(UnsupportedOperationException.class, () -> results.put(u3, MatchResult.WIN));
    }

    @Test
    void updateUsersBasedOnResult(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        match.end(Map.of(u1,MatchResult.WIN,u2,MatchResult.LOSS));

        verify(u1).recordWin(GameType.CHESS);
        verify(u2).recordLoss(GameType.CHESS);

        verifyNoMoreInteractions(u1,u2);
    }

    @Test
    void endCannotBeCalledTwice(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        match.end(Map.of(u1,MatchResult.WIN,u2,MatchResult.LOSS));

        Instant endTime = match.getEndTime();

        // Attempt to end match again
        match.end(Map.of(u1,MatchResult.WIN,u2,MatchResult.LOSS));

        // End time should not have changed
        assertEquals(endTime, match.getEndTime());

        // Ensure wins/losses were only recorded once
        verify(u1).recordWin(GameType.CHESS);
        verify(u2).recordLoss(GameType.CHESS);

        verifyNoMoreInteractions(u1,u2);
    }

    @Test
    void throwsIfResultUnknownPlayer(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        UserProfile u3 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        assertThrows(IllegalArgumentException.class,() -> match.end(Map.of(u1,MatchResult.WIN,u3,MatchResult.LOSS)));
    }

    @Test
    void getEmptyResultsBeforeEnd(){
        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        Match match = new Match(GameType.CHESS, List.of(u1,u2));

        Map<UserProfile, MatchResult> results = match.getResults();

        assertEquals(Map.of(), results);
    }
}
