package matchmaking;

import gameplatform.profile_and_authentication.GameStats;
import gameplatform.profile_and_authentication.UserProfile;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doReturn;

public class MatchmakingManagerTest {

    @Test
    void constructor_initialState(){
        GameType gameType = GameType.CHESS;

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                new MatchQueue(),
                38,
                2
        );

        //Ensure correct game type and strategy
        assertEquals(gameType,manager.getGameType());
        assertTrue(manager.getStrategy() instanceof LooseMatchMaking);
    }

    @Test
    void onQueueSizeChanged_strictToLooseStrategy(){
        GameType gameType = GameType.CHESS;

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                new MatchQueue(),
                5,
                2
        );

        // Size reaches threshold -> strict strategy
        manager.onQueueSizeChanged(5);

        // Size drops below threshold -> loose strategy
        manager.onQueueSizeChanged(4);

        assertTrue(manager.getStrategy() instanceof LooseMatchMaking);
    }

    @Test
    void onQueueSizeChanged_looseToStrictStrategy(){
        GameType gameType = GameType.CHESS;

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                new MatchQueue(),
                5,
                2
        );

        // Size below threshold -> loose strategy
        manager.onQueueSizeChanged(4);

        // Size meets threshold -> strict strategy
        manager.onQueueSizeChanged(5);

        assertTrue(manager.getStrategy() instanceof StrictMatchMaking);
    }

    @Test
    void findMatchNow_BelowMinimumThresholdReturnsEmpty(){
        GameType gameType = GameType.CHESS;
        UserProfile u1 = mock(UserProfile.class);

        MatchQueue matchQueue = mock(MatchQueue.class);

        // Below minimum threshold
        when(matchQueue.snapshot()).thenReturn(List.of(u1));

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueue,
                10,
                2
        );

        // Should return an empty Optional when not enough players present
        assertEquals(Optional.empty(), manager.findMatchNow());
    }

    @Test
    void findMatchNow_strategyFindsNoPlayersReturnsEmpty(){
        GameType gameType = GameType.CHESS;

        // Mock ratings to ensure no valid match exists
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1190);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        MatchQueue matchQueue = mock(MatchQueue.class);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueue,
                10,
                2
        );

        // Manager attempts to match users, but strategy finds no compatible pair
        manager.joinAndMatch(u1);
        manager.joinAndMatch(u2);

        assertEquals(Optional.empty(),manager.findMatchNow());
    }

    @Test
    void findMatchNow_queueRemoveMatchedUsersFailsReturnsEmpty(){
        GameType gameType = GameType.CHESS;

        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);

        // Mock compatible ratings to ensure players would match
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);

        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        // Spy queue where removal fails
        MatchQueue matchQueue = new  MatchQueue();
        MatchQueue matchQueueSpy = spy(matchQueue);

        // Force removeMatchedUsers to fail
        doReturn(false).when(matchQueueSpy).removeMatchedUsers(List.of(u1,u2));

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueueSpy,
                10,
                2
        );

        // Both joinAndMatch() calls do call findMatchNow() but making these calls do not manipulate any content
        // Calls were used to add users to the queue
        manager.joinAndMatch(u1);
        manager.joinAndMatch(u2);

        assertEquals(Optional.empty(),manager.findMatchNow());
    }

    @Test
    void joinAndMatch_StrategySelectsPlayersAndQueueRemovesThemReturnsMatch(){
        GameType gameType = GameType.CHESS;

        // Compatible player ratings
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                new MatchQueue(),
                10,
                2
        );

        manager.joinAndMatch(u1);

        // Second join -> manager should form a match
        Optional<Match> match = manager.joinAndMatch(u2);

        assertEquals(List.of(u1,u2),match.get().getPlayers());
    }

    @Test
    void joinAndMatch_EnqueueFailsReturnsEmpty(){
        GameType gameType = GameType.CHESS;

        // Compatible ratings
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        // Spy queue to force enqueue failure
        MatchQueue matchQueue = new  MatchQueue();
        MatchQueue matchQueueSpy = spy(matchQueue);
        doReturn(false).when(matchQueueSpy).enqueue(u2);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueueSpy,
                10,
                2
        );

        manager.joinAndMatch(u1);

        // If enqueue fails -> no match attempt is made
        assertEquals(Optional.empty(),manager.joinAndMatch(u2));
    }

    @Test
    void joinAndMatch_EnqueueSucceedsButNoMatchFoundReturnsEmpty(){
        GameType gameType = GameType.CHESS;

        // Ratings too far apart to match
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(1190);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        // Queue mocked so snapshot returns empty, preventing match
        MatchQueue matchQueue = mock(MatchQueue.class);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueue,
                10,
                2
        );

        manager.joinAndMatch(u1);

        // No valid match should return empty Optional
        assertEquals(Optional.empty(),manager.joinAndMatch(u2));
    }

    @Test
    void leave_successfulQueueRemovalReturnsTrue(){
        GameType gameType = GameType.CHESS;

        // Ratings too far apart to match
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(2010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                new MatchQueue(),
                10,
                2
        );

        // Large rating difference will not match the users
        manager.joinAndMatch(u1);
        manager.joinAndMatch(u2);

        assertTrue(manager.leave(u2));
    }

    @Test
    void leave_failedQueueRemovalReturnsFalse(){
        GameType gameType = GameType.CHESS;

        // Ratings too far apart to match
        GameStats gs1 = mock(GameStats.class);
        GameStats gs2 = mock(GameStats.class);
        Mockito.when(gs1.getSkillRating()).thenReturn(1000);
        Mockito.when(gs2.getSkillRating()).thenReturn(2010);

        UserProfile u1 = mock(UserProfile.class);
        UserProfile u2 = mock(UserProfile.class);
        Mockito.when(u1.getGameStats(GameType.CHESS)).thenReturn(gs1);
        Mockito.when(u2.getGameStats(GameType.CHESS)).thenReturn(gs2);

        // Spy queue to force removal failure
        MatchQueue matchQueue = new  MatchQueue();
        MatchQueue matchQueueSpy = spy(matchQueue);
        doReturn(false).when(matchQueueSpy).remove(u2);

        MatchmakingManager manager = new MatchmakingManager(
                gameType,
                matchQueueSpy,
                10,
                2
        );

        manager.joinAndMatch(u1);
        manager.joinAndMatch(u2);

        // queue.remove return false manager.leave should return false
        assertFalse(manager.leave(u2));
    }
}