package gui;

import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.UserProfile;
import gameplatform.profile_and_authentication.GameStats;

import javax.swing.*;
import java.awt.*;

public class ViewProfile extends JFrame {

    public ViewProfile(String username, String email) {
        setTitle("My Profile");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        panel.add(new JLabel("Username:"));
        panel.add(new JLabel(username));

        panel.add(new JLabel("Email:"));
        panel.add(new JLabel(email));

        panel.add(new JLabel("Games Played:"));
        panel.add(new JLabel("0"));   // you can hook this to stats later

        panel.add(new JLabel("Wins:"));
        panel.add(new JLabel("0"));

        panel.add(new JLabel("Losses:"));
        panel.add(new JLabel("0"));

        add(panel);
        this.setVisible(true);
    }

    public ViewProfile(User currentUser, UserDatabaseStub db) {
    }
}
