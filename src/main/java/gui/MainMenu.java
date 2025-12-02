package gui;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.User;

import javax.swing.*;
import java.awt.*;

// For everything other than login screen
// NEed to link to myFrame
public class MainMenu extends JFrame {

    private final AuthenticationManager auth;
    private final UserDatabaseStub db;
    private final User currentUser;

    public MainMenu(AuthenticationManager auth, UserDatabaseStub db, User currentUser) {
        this.auth = auth;
        this.db = db;
        this.currentUser = currentUser;

        setTitle("Main Menu");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));

        JButton joinMatchBtn = new JButton("Join Match");
        JButton leaderboardBtn = new JButton("View Leaderboard");
        JButton viewProfileBtn = new JButton("View Profile");
        JButton searchProfilesBtn = new JButton("Search Profiles");
        JButton manageAccountBtn = new JButton("Manage Account");
        JButton logoutBtn = new JButton("Logout");

        panel.add(joinMatchBtn);
        panel.add(leaderboardBtn);
        panel.add(viewProfileBtn);
        panel.add(searchProfilesBtn);
        panel.add(manageAccountBtn);
        panel.add(logoutBtn);

        add(panel);
        this.setVisible(true);

        // View Profile:
        viewProfileBtn.addActionListener(e -> {
            new ViewProfile(currentUser, db).setVisible(true);
        });
    }
}
