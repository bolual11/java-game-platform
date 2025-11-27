package gameplatform.profile_and_authentication;

import java.time.LocalDateTime;
import java.util.UUID;

/*
*  Represents an active user session
* */
public class UserSession {
    private final String sessionId;
    private final User user;
    private final LocalDateTime createdAt;
    private LocalDateTime lastActivityAt;
    private boolean isActive;
    private static final int SESSION_TIMEOUT_MINUTES = 60;

    /*
    *  Creates a new session for a user
    * */
    public UserSession(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        this.sessionId = generateSessionId();
        this.user = user;
        this.createdAt = LocalDateTime.now();
        this.lastActivityAt = LocalDateTime.now();
        this.isActive = true;
    }

    /*
    *  Generates a unique session ID
    * */
    private String generateSessionId() {
        return "SESSION-" + UUID.randomUUID().toString();
    }

    /*
    *  Updates the last activity timestamp
    * */
    public void updateActivity() {
        if (!isActive) {
            return;
        }
        this.lastActivityAt = LocalDateTime.now();
    }

    /*
    *  Checks if session has expired due to inactivity
    * */
    public boolean isExpired() {
        if (!isActive) {
            return true;
        }

        LocalDateTime expirationTime = lastActivityAt.plusMinutes(SESSION_TIMEOUT_MINUTES);
        return LocalDateTime.now().isAfter(expirationTime);
    }

    /*
    *  Invalidates the session (logout)
    * */
    public void invalidate() {
        this.isActive = false;
    }

    /*
    *  Gets remaining time before session expires
    * */
    public long getMinutesUntilExpiration() {
        if (!isActive || isExpired()) {
            return 0;
        }

        LocalDateTime expirationTime = lastActivityAt.plusMinutes(SESSION_TIMEOUT_MINUTES);
        return java.time.Duration.between(LocalDateTime.now(), expirationTime).toMinutes();
    }

    public String getSessionId() {
        return sessionId;
    }

    public User getUser() {
        return user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastActivityAt() {
        return lastActivityAt;
    }

    public boolean isActive() {
        return isActive && !isExpired();
    }

    @Override
    public String toString() {
        return String.format("UserSession[id=%s, user=%s, active=%s, minutesLeft=%d]",
                sessionId, user.getUsername(), isActive(), getMinutesUntilExpiration());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        UserSession session = (UserSession) obj;
        return sessionId.equals(session.sessionId);
    }

    @Override
    public int hashCode() {
        return sessionId.hashCode();
    }
}