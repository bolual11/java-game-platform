package gameplatform.profile_and_authentication;

import java.time.LocalDateTime;
import java.util.UUID;


/*
*  Represents a user account in the platform
* */
public class User {
    private final String userId;
    private String username;
    private String passwordHash;
    private String email;
    private final LocalDateTime createdAt;
    private LocalDateTime lastLogin;
    private boolean isActive;
    private UserProfile profile;

    /*
    *  Constructor for creating a new user
    * */
    public User(String username, String passwordHash, String email) {
        if (!isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username");
        }
        if (passwordHash == null || passwordHash.isEmpty()) {
            throw new IllegalArgumentException("Invalid password hash");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }

        this.userId = generateUserId();
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.createdAt = LocalDateTime.now();
        this.isActive = true;
        this.profile = null;
    }

    /*
    *  Constructor when loading existing user form database
    * */
    public User(String userId, String username, String passwordHash, String email, LocalDateTime createdAt, LocalDateTime lastLogin, boolean isActive) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.createdAt = createdAt;
        this.lastLogin = lastLogin;
        this.isActive = isActive;
        this.profile = null;
    }

    /*
    *  Validates username format
    *  Username requires 3-20 characters, alphanumeric and underscore only
    * */
    private boolean isValidUsername(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9_-]{3,20}$");
    }

    /*
     *  Validates email format
     * */
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    /*
    *  Generates a unique userId using UUID
    * */
    private String generateUserId() {
        return "USER-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /*
    *  Verifies if provided password matches stored hash
    * */
    public boolean verifyPassword(String passwordHash) {
        if (passwordHash == null || passwordHash.isEmpty()) {
            return false;
        }
        return this.passwordHash.equals(passwordHash);
    }

    /*
    *  Updates last login timestamp
    * */
    public void recordLogin() {
        this.lastLogin = LocalDateTime.now();
    }

    /*
    *  Updates user password
    * */
    public boolean changePassword(String oldPasswordHash, String newPasswordHash) {
        if (!verifyPassword(oldPasswordHash)) {
            return false;
        }
        if (newPasswordHash == null || newPasswordHash.isEmpty()) {
            return false;
        }
        this.passwordHash = newPasswordHash;
        return true;
    }

    /*
    *  Deactivates user account
    * */
    public void deactivate() {
        this.isActive = false;
    }

    /*
     *  Reactivates user account
     * */
    public void reactivate() {
        this.isActive = true;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public boolean isActive() {
        return isActive;
    }

    public UserProfile getProfile() {
        return profile;
    }

    public void setProfile(UserProfile profile) {
        this.profile = profile;
    }

    public boolean setUsername(String newUsername) {
        if (!isValidUsername(newUsername)) {
            return false;
        }
        this.username = newUsername;
        return true;
    }

    public boolean setEmail(String newEmail) {
        if (!isValidEmail(newEmail)) {
            return false;
        }
        this.email = newEmail;
        return true;
    }

    @Override
    public String toString() {
        return String.format("User[id=%s, username=%s, email=%s, active=%s, created=%s]",
                userId, username, email, isActive, createdAt);
    }

    /*
    *  Checks equality based on userId which is a unique identifier
    * */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        User user = (User) o;
        return userId.equals(user.userId);
    }

    public int hashCode() {
        return userId.hashCode();
    }


}
