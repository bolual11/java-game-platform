package matchmaking;

import gameplatform.profile_and_authentication.GameStats;
import gameplatform.profile_and_authentication.UserProfile;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class StrictMatchmakingTest {
    @Test
    void insufficientPlayersQueued(){
        StrictMatchMaking lmm = new StrictMatchMaking(GameType.CHESS);

        //Pass empty list as the snapshot of the queue
        Optional<List<UserProfile>> result = lmm.pickPlayersForMatch(List.of());

        assertTrue(result.isEmpty());
    }

    @Test
    void MatchesTwoPlayers(){
        //RATING_DIFF = 35
        StrictMatchMaking lmm = new StrictMatchMaking(GameType.CHESS);

        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        GameStats gs3 = mock(GameStats.class);
        GameStats gs4 = mock(GameStats.class);
        GameStats gs5 = mock(GameStats.class);

        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1190);
        Mockito.when(gs3.getSkillRating()).thenReturn(810);
        Mockito.when(gs4.getSkillRating()).thenReturn(1030);
        Mockito.when(gs5.getSkillRating()).thenReturn(1005);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        UserProfile u3 = mock(UserProfile.class);
        UserProfile u4 = mock(UserProfile.class);
        UserProfile u5 = mock(UserProfile.class);

        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);
        Mockito.when(u3.getGameStats(GameType.CHESS)).thenReturn(gs3);
        Mockito.when(u4.getGameStats(GameType.CHESS)).thenReturn(gs4);
        Mockito.when(u5.getGameStats(GameType.CHESS)).thenReturn(gs5);

        Optional<List<UserProfile>> result = lmm.pickPlayersForMatch(List.of(u1, u2, u3, u4, u5));

        /*
         * pickPlayersForMatch() will begin from the start of the queue (u1) and find the first match
         * within the RATTING_DIF.
         *
         * The result will match u1 with u4 as they are the first match up within the RATING_DIFF, even though u5 is
         * a closer match (based on rating), u4 is given priority because of their position in the queue.
         */
        assertEquals(Optional.of(List.of(u1,u4)),result);
    }

    @Test
    void noMatchesFound(){
        //RATING_DIFF = 35
        StrictMatchMaking lmm = new StrictMatchMaking(GameType.CHESS);

        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        GameStats gs3 = mock(GameStats.class);
        GameStats gs4 = mock(GameStats.class);
        GameStats gs5 = mock(GameStats.class);

        Mockito.when(gs1.getSkillRating()).thenReturn(600);
        Mockito.when(gs2.getSkillRating()).thenReturn(1190);
        Mockito.when(gs3.getSkillRating()).thenReturn(810);
        Mockito.when(gs4.getSkillRating()).thenReturn(2020);
        Mockito.when(gs5.getSkillRating()).thenReturn(3010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        UserProfile u3 = mock(UserProfile.class);
        UserProfile u4 = mock(UserProfile.class);
        UserProfile u5 = mock(UserProfile.class);

        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);
        Mockito.when(u3.getGameStats(GameType.CHESS)).thenReturn(gs3);
        Mockito.when(u4.getGameStats(GameType.CHESS)).thenReturn(gs4);
        Mockito.when(u5.getGameStats(GameType.CHESS)).thenReturn(gs5);

        Optional<List<UserProfile>> result = lmm.pickPlayersForMatch(List.of(u1, u2, u3, u4, u5));

        /*
         * pickPlayersForMatch() will begin from the start of the queue (u1) and find the first match
         * within the RATTING_DIF.
         *
         * The result will return an empty Optional as all user skill ratings are not within the RATING_DIFF.
         */
        assertEquals(Optional.empty(),result);
    }
}