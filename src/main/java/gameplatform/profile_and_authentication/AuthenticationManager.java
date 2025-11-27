package gameplatform.profile_and_authentication;

import java.util.HashMap;
import java.util.Map;

/*
*  Manages user authentication operations such as login, logout, and registration
* */
public class AuthenticationManager {

    private final UserDatabaseStub database;
    private final Map<String, UserSession> activeSessions;

    /*
    *  Constructor initializes the authentication manager
    * */
    public AuthenticationManager(UserDatabaseStub database) {
        if (database == null) {
            throw new IllegalArgumentException("Database cannot be null");
        }
        this.database = database;
        this.activeSessions = new HashMap<>();
    }

    /*
    *  Registers a new user account
    * */
    public User register(String username, String password, String email) {
        if (username == null || password == null || email == null) {
            return null;
        }

        if (database.usernameExists(username) || database.emailExists(email)) {
            return null;
        }

        String passwordHash = hashPassword(password);
        User newUser = new User(username, passwordHash, email);
        boolean saved = database.saveUser(newUser);

        return saved ? newUser : null;
    }

    /*
    *  Authenticates a user and creates a new session
    * */
    public UserSession login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        String passwordHash = hashPassword(password);
        User user = database.validateCredentials(username, passwordHash);

        if (user == null) {
            return null;
        }

        user.recordLogin();
        database.updateUser(user);

        UserSession session = new UserSession(user);
        activeSessions.put(session.getSessionId(), session);

        return session;
    }


    /*
    *  Logs out a user by invalidating their session
    * */
    public boolean logout(String sessionId) {
        if (sessionId == null) {
            return false;
        }

        UserSession session = activeSessions.remove(sessionId);
        if (session != null) {
            session.invalidate();
            return true;
        }

        return false;
    }

    /*
    *  Validates if a session is still active and valid
    * */
    public boolean isSessionValid(String sessionId) {
        if (sessionId == null) {
            return false;
        }

        UserSession session = activeSessions.get(sessionId);
        if (session == null || session.isExpired()) {
            activeSessions.remove(sessionId);
            return false;
        }

        return session.isActive();
    }

    public User getUserFromSession(String sessionId) {
        if (!isSessionValid(sessionId)) {
            return null;
        }

        return activeSessions.get(sessionId).getUser();
    }

    public boolean changePassword(String username, String oldPassword, String newPassword) {
        if (username == null || oldPassword == null || newPassword == null) {
            return false;
        }

        User user = database.getUserByUsername(username);
        if (user == null) {
            return false;
        }

        String oldPasswordHash = hashPassword(oldPassword);
        String newPasswordHash = hashPassword(newPassword);

        boolean changed = user.changePassword(oldPasswordHash, newPasswordHash);
        if (changed) {
            database.updateUser(user);
        }

        return changed;
    }

    /*
    *  Hashes a password for secure storage
    * */
    private String hashPassword(String password) {
        return "HASH_" + password.hashCode() + "_" + password.length();
    }

    public int getActiveSessionCount() {
        return activeSessions.size();
    }
}
