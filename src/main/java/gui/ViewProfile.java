package gui;

import javax.swing.*;
import java.awt.*;

public class ViewProfile extends JFrame {

    public ViewProfile() {
        setTitle("My Profile");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        panel.add(new JLabel("Username:"));
        panel.add(new JLabel("demoUser"));

        panel.add(new JLabel("Email:"));
        panel.add(new JLabel("demo@example.com"));

        panel.add(new JLabel("Games Played:"));
        panel.add(new JLabel("0"));

        panel.add(new JLabel("Wins:"));
        panel.add(new JLabel("0"));

        panel.add(new JLabel("Losses:"));
        panel.add(new JLabel("0"));

        add(panel);
    }
}
