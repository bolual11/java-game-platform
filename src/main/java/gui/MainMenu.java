package gui;

import javax.swing.*;
import java.awt.*;

// NEed to link to myFrame
public class MainMenu extends JFrame {

    public MainMenu() {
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

        // View Profile:
        viewProfileBtn.addActionListener(e -> {
            // for now just open a simple profile window
            new ViewProfile().setVisible(true);
        });
    }
}
