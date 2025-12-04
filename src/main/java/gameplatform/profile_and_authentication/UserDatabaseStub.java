package gameplatform.profile_and_authentication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/*
*  Stub implementation of user database
*  This project uses HashMap for storage, but in production, this connects to a real database.
* */
public class UserDatabaseStub {
    private final Map<String, User> usersByUserId;
    private final Map<String, User> usersByUsername;
    private final Map<String, User> usersByEmail;

    /*
    *  Constructor to initialize empty storage
    * */
    public UserDatabaseStub() {
        this.usersByUserId = new HashMap<>();
        this.usersByUsername = new HashMap<>();
        this.usersByEmail = new HashMap<>();
    }

    /*
    *  Saves a new user to the database
    *  Validates username and email before saving
    * */
    public boolean saveUser(User user) {
        if (user == null) {
            return false;
        }

        if (usersByUsername.containsKey(user.getUsername())) {
            return false;
        }

        if (usersByEmail.containsKey(user.getEmail())) {
            return false;
        }

        usersByUserId.put(user.getUserId(), user);
        usersByUsername.put(user.getUsername(), user);
        usersByEmail.put(user.getEmail(), user);
        return true;
    }

    public User getUserById(String userId) {
        if (userId == null) {
            return null;
        }

        return usersByUserId.get(userId);
    }

    public User getUserByUsername(String username) {
        if (username == null) {
            return null;
        }

        return usersByUsername.get(username);
    }

    public User getUserByEmail(String email) {
        if (email == null) {
            return null;
        }
        return usersByEmail.get(email);
    }

    /*
    *  Checks if a username is already taken
    * */
    public boolean usernameExists(String username) {
        return usersByUsername.containsKey(username);
    }

//    /*
//     *  Checks if an email is already registered
//     * */
    public boolean emailExists(String email) {
        return usersByEmail.containsKey(email);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(usersByUserId.values());
    }

    public List<User> getActiveUsers() {
        List<User> activeUsers = new ArrayList<>();
        for (User user : usersByUserId.values()) {
            if (user.isActive()) {
                activeUsers.add(user);
            }
        }
        return activeUsers;
    }

    public int getUserCount() {
        return usersByUserId.size();
    }

    /*
    *  Updates an existing user in the database
    *  Handles username and email changes by updating indices
    * */
    public boolean updateUser(User user) {
        if (user == null) {
            return false;
        }

        User existingUser = usersByUserId.get(user.getUserId());
        if (existingUser == null) {
            return false;
        }

        // If username changed, check for duplicates and update index
        if (!existingUser.getUsername().equals(user.getUsername())) {
            if (usersByUsername.containsKey(user.getUsername())) {
                return false;
            }
            usersByUsername.remove(existingUser.getUsername());
            usersByUsername.put(user.getUsername(), user);
        }

        // If email changed, check for duplicates and update index
        if (!existingUser.getEmail().equals(user.getEmail())) {
            if (usersByEmail.containsKey(user.getEmail())) {
                return false;
            }
            usersByEmail.remove(existingUser.getEmail());
            usersByEmail.put(user.getEmail(), user);
        }


        usersByUserId.put(user.getUserId(), user); // Updates main storage

        return true;
    }

    public boolean deleteUser(String userId) {
        if (userId == null) {
            return false;
        }

        User user = usersByUserId.get(userId);
        if (user == null) {
            return false;
        }

        usersByUserId.remove(userId);
        usersByUsername.remove(user.getUsername());
        usersByEmail.remove(user.getEmail());

        return true;
    }

    /*
    *  Clears all users from database
    * */
    public void clearAll() {
        usersByUserId.clear();
        usersByUsername.clear();
        usersByEmail.clear();
    }

    /*
    *  returns database stats for debugging
    * */
    public String getStats() {
        int totalUsers = getUserCount();
        int activeUsers = (int) usersByUserId.values().stream().filter(User::isActive).count();

        return String.format("Database Stats: Total Users=%d, Active=%d, Inactive=%d",
                totalUsers, activeUsers, totalUsers - activeUsers);
    }


    /*
    *  Validates user credentials
    *  Used by Authentication Manager
    * */
    public User validateCredentials(String username, String passwordHash) {
        User user = usersByUsername.get(username);

        if (user == null) {
            return null;
        }

        if (!user.isActive()) {
            return null;
        }

        if (!user.verifyPassword(passwordHash)) {
            return null;
        }

        return user;
    }

    /*
    *  PLACEHOLDER FUNCTION: In production, this would establish database connection
    * */
    public void connectToDatabase() {
        System.out.println("STUB: Database Connection");
    }

    /*
     *  PLACEHOLDER FUNCTION: In production, this would close database connection
     * */
    public void disconnectFromDatabase() {
        System.out.println("STUB: Database Disconnection");
    }

    /*
     *  PLACEHOLDER FUNCTION: In production, this would execute SQL queries
     * */
    public Object executeQuery(String query) {
        System.out.println("STUB: Execute query: " + query);
        return null;
    }



}
