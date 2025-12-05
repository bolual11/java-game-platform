package gameplatform.profile_and_authentication;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *  Test class for User
 */
public class UserTest {

    /**
     *  Test creation of a valid user
     */
    @Test
    public void testValidUserCreation() {
        User user = new User("testUser", "hashedPass123", "test@ucalgary.ca");

        assertNotNull(user.getUserId());
        assertEquals("testUser", user.getUsername());
        assertEquals("test@ucalgary.ca", user.getEmail());
        assertTrue(user.isActive());
        assertNotNull(user.getCreatedAt());
        assertNull(user.getLastLogin());
    }

    /**
     *  Test username validation
     */
    @Test
    public void testInvalidUsername() {
        // Case 1: Too short
        assertThrows(IllegalArgumentException.class, () ->
                new User("ab", "hash", "test@ucalgary.ca"));

        // Case 2: Too long
        assertThrows(IllegalArgumentException.class, () ->
                new User("a".repeat(21), "hash", "test@ucalgary.ca"));

        // Case 3: Invalid characters
        assertThrows(IllegalArgumentException.class, () ->
                new User("user@123", "hash", "test@ucalgary.ca"));
    }

    /**
     *  Test email validation
     */
    @Test
    public void testInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () ->
                new User("validUser", "hash", "notanemail"));

        assertThrows(IllegalArgumentException.class, () ->
                new User("validUser", "hash", "missing@domain"));
    }

    /**
     *  Test password verification
     */
    @Test
    public void testPasswordVerification() {
        User user = new User("testUser", "correctHash", "test@ucalgary.ca");

        assertTrue(user.verifyPassword("correctHash"));
        assertFalse(user.verifyPassword("wrongHash"));
        assertFalse(user.verifyPassword(null));
        assertFalse(user.verifyPassword(""));
    }

    /**
     *  Test password change
     */
    @Test
    public void testChangePassword() {
        User user = new User("testUser", "oldHash", "test@ucalgary.ca");

        // Case 1: Successful change
        assertTrue(user.changePassword("oldHash", "newHash"));
        assertTrue(user.verifyPassword("newHash"));

        // Case 2: Wrong old password
        assertFalse(user.changePassword("wrongOld", "anotherNew"));

        // Case 3: Invalid new password
        assertFalse(user.changePassword("newHash", null));
        assertFalse(user.changePassword("newHash", ""));
    }

    /**
     *  Test recording of login
     */
    @Test
    public void testRecordLogin() {
        User user = new User("testUser", "hash", "test@ucalgary.ca");

        assertNull(user.getLastLogin());
        user.recordLogin();
        assertNotNull(user.getLastLogin());
    }

    /**
     *  Test account activation and deactivation
     */
    @Test
    public void testActivateDeactivate() {
        User user = new User("testUser", "hash", "test@ucalgary.ca");

        assertTrue(user.isActive());
        user.deactivate();
        assertFalse(user.isActive());
        user.reactivate();
        assertTrue(user.isActive());
    }

    /**
     *  Test updating of username
     */
    @Test
    public void testSetUsername() {
        User user = new User("testUser", "hash", "test@ucalgary.ca");

        assertTrue(user.setUsername("newUser"));
        assertEquals("newUser", user.getUsername());

        // Invalid usernames
        assertFalse(user.setUsername("ab"));  // too short
        assertFalse(user.setUsername("a".repeat(21)));  // too long
        assertFalse(user.setUsername("user@123"));  // invalid chars
    }

    /**
     *  Test updating of email
     */
    @Test
    public void testSetEmail() {
        User user = new User("testUser", "hash", "test@ucalgary.ca");

        assertTrue(user.setEmail("new@ucalgary.ca"));
        assertEquals("new@ucalgary.ca", user.getEmail());

        // Invalid emails
        assertFalse(user.setEmail("notanemail"));
        assertFalse(user.setEmail("missing@domain"));
    }

    /**
     *  Test user linking with profile
     */
    @Test
    public void testProfileLinking() {
        User user = new User("testUser", "hash", "test@ucalgary.ca");

        assertNull(user.getProfile());

        UserProfile profile = new UserProfile(user);
        assertEquals(profile, user.getProfile());
    }

    /**
     *  Test user equality comparison
     */
    @Test
    public void testEquals() {
        User user1 = new User("user1", "hash", "test1@ucalgary.ca");
        User user2 = new User("user2", "hash", "test2@ucalgary.ca");

        assertEquals(user1, user1);  // same object
        assertNotEquals(user1, user2);  // different users
        assertNotEquals(user1, null);
    }
}