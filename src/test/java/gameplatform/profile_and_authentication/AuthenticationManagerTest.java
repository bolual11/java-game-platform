package gameplatform.profile_and_authentication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *  Test class for AuthenticationManager
 */
public class AuthenticationManagerTest {

    private UserDatabaseStub db;
    private AuthenticationManager auth;

    /**
     *  Setup before each test to create database and authentication manager
     */
    @BeforeEach
    public void setup() {
        db = new UserDatabaseStub();
        auth = new AuthenticationManager(db);
    }

    /**
     *  Test registration of a new user
     */
    @Test
    public void registerNewUser() {
        User user = auth.register("alpha", "pass123", "alpha@ucalgary.ca");
        assertNotNull(user);
        assertEquals("alpha", user.getUsername());
    }

    /**
     *  Test rejection of duplicated names
     */
    @Test
    public void registerDuplicateUsername() {
        auth.register("bravo", "pass", "bravo@ucalgary.ca");
        User duplicate = auth.register("bravo", "pass", "other@ucalgary.ca");
        assertNull(duplicate);
    }

    /**
     *  Test rejection of duplicated emails
     */
    @Test
    public void registerDuplicateEmail() {
        auth.register("bravo", "pass", "same@ucalgary.ca");
        User duplicate = auth.register("charlie", "pass", "same@ucalgary.ca");
        assertNull(duplicate);
    }

    /**
     *  Test successful login
     */
    @Test
    public void loginSuccess() {
        auth.register("delta", "mypass", "delta@ucalgary.ca");
        UserSession session = auth.login("delta", "mypass");
        assertNotNull(session);
        assertTrue(session.isActive());
    }

    /**
     *  Test failed login with incorrect password
     */
    @Test
    public void loginWrongPassword() {
        auth.register("echo", "correct", "echo@ucalgary.ca");
        UserSession session = auth.login("echo", "wrong");
        assertNull(session);
    }

    /**
     *  Test failed login for missing user
     */
    @Test
    public void loginNonexistentUser() {
        UserSession session = auth.login("nobody", "pass");
        assertNull(session);
    }

    /**
     *  Test invalidation of session
     */
    @Test
    public void logoutRemovesSession() {
        auth.register("foxtrot", "pass", "foxtrot@ucalgary.ca");
        UserSession session = auth.login("foxtrot", "pass");
        String id = session.getSessionId();

        assertTrue(auth.logout(id));
        assertFalse(auth.isSessionValid(id));
    }

    /**
     *  Test validation of session
     */
    @Test
    public void sessionValidation() {
        auth.register("golf", "pass", "golf@ucalgary.ca");
        UserSession session = auth.login("golf", "pass");

        assertTrue(auth.isSessionValid(session.getSessionId()));
        auth.logout(session.getSessionId());
        assertFalse(auth.isSessionValid(session.getSessionId()));
    }

    /**
     *  Test retrieval of users from valid session
     */
    @Test
    public void getUserFromValidSession() {
        auth.register("hotel", "pass", "hotel@ucalgary.ca");
        UserSession session = auth.login("hotel", "pass");

        User user = auth.getUserFromSession(session.getSessionId());
        assertNotNull(user);
        assertEquals("hotel", user.getUsername());
    }

    /**
     *  Test retrieval of users from invalid session
     */
    @Test
    public void getUserFromInvalidSession() {
        User user = auth.getUserFromSession("fake-id");
        assertNull(user);
    }

    /**
     *  Test password change
     */
    @Test
    public void changePasswordSuccess() {
        auth.register("india", "old", "india@ucalgary.ca");

        assertTrue(auth.changePassword("india", "old", "new"));
        assertNotNull(auth.login("india", "new"));
        assertNull(auth.login("india", "old"));
    }

    /**
     *  Test failed password change
     */
    @Test
    public void changePasswordWrongOld() {
        auth.register("juliet", "correct", "juliet@ucalgary.ca");
        assertFalse(auth.changePassword("juliet", "wrong", "new"));
    }

    /**
     *  Test active session count tracking
     */
    @Test
    public void activeSessionCount() {
        assertEquals(0, auth.getActiveSessionCount());

        auth.register("kilo", "pass", "kilo@ucalgary.ca");
        auth.login("kilo", "pass");
        assertEquals(1, auth.getActiveSessionCount());

        auth.register("lima", "pass", "lima@ucalgary.ca");
        UserSession session2 = auth.login("lima", "pass");
        assertEquals(2, auth.getActiveSessionCount());

        auth.logout(session2.getSessionId());
        assertEquals(1, auth.getActiveSessionCount());
    }
}