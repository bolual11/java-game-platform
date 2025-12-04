package gameplatform.profile_and_authentication;

import matchmaking.GameType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for UserProfile
 */
public class UserProfileTest {

    /**
     *  Test profile creation and linking to user
     */
    @Test
    public void createProfile() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        assertNotNull(profile.getProfileId());
        assertEquals(user, profile.getUser());
        assertEquals("test", profile.getDisplayName());
        assertEquals(profile, user.getProfile());
    }

    /**
     *  Test setting display name with valid and invalid inputs
     */
    @Test
    public void setDisplayName() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        assertTrue(profile.setDisplayName("Arteezy"));
        assertEquals("Arteezy", profile.getDisplayName());

        assertFalse(profile.setDisplayName("ab"));  // too short
        assertFalse(profile.setDisplayName("a".repeat(31)));  // too long
    }

    /**
     *  Test setting bio with valid and invalid inputs
     */
    @Test
    public void setBio() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        assertTrue(profile.setBio("I love games"));
        assertEquals("I love games", profile.getBio());

        assertFalse(profile.setBio("a".repeat(501)));  // too long
    }

    /**
     *  Test recording wins updates stats correctly
     */
    @Test
    public void recordWin() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        profile.recordWin(GameType.CHESS);

        assertEquals(1, profile.getTotalWins());
        assertEquals(1, profile.getTotalGamesPlayed());
        assertTrue(profile.hasPlayedGame(GameType.CHESS));
    }

    /**
     *  Test recording losses updates stats correctly
     */
    @Test
    public void recordLoss() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        profile.recordLoss(GameType.GOGAME);

        assertEquals(1, profile.getTotalLosses());
        assertEquals(1, profile.getTotalGamesPlayed());
    }

    /**
     *  Test recording draws updates stats correctly
     */
    @Test
    public void recordDraw() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        profile.recordDraw(GameType.TICTACTOE);

        assertEquals(0, profile.getTotalWins());
        assertEquals(0, profile.getTotalLosses());
        assertEquals(1, profile.getTotalGamesPlayed());
    }

    /**
     *  Test win rate calculation
     */
    @Test
    public void calculateWinRate() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        profile.recordWin(GameType.CHESS);
        profile.recordWin(GameType.CHESS);
        profile.recordLoss(GameType.CHESS);

        assertEquals(66.66, profile.getOverallWinRate(), 0.1);
    }

    /**
     *  Test getting game-specific stats
     */
    @Test
    public void getGameStats() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        profile.recordWin(GameType.CHESS);
        profile.recordWin(GameType.CHESS);

        GameStats chess = profile.getGameStats(GameType.CHESS);
        assertNotNull(chess);
        assertEquals(2, chess.getWins());

        assertNull(profile.getGameStats(GameType.GOGAME));
    }

    /**
     *  Test checking if user has played a game
     */
    @Test
    public void hasPlayedGame() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        assertFalse(profile.hasPlayedGame(GameType.CHESS));

        profile.recordWin(GameType.CHESS);
        assertTrue(profile.hasPlayedGame(GameType.CHESS));
    }

    /**
     *  Test profile visibility setting
     */
    @Test
    public void setPublic() {
        User user = new User("test", "hash", "test@ucalgary.ca");
        UserProfile profile = new UserProfile(user);

        assertTrue(profile.isPublic());
        profile.setPublic(false);
        assertFalse(profile.isPublic());
    }
}