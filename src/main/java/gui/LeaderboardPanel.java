package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// https://coderanch.com/t/336920/java/implement-table-model-JTable

public class LeaderboardPanel extends JPanel {

    private JTable table;

    public LeaderboardPanel() {
        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Leaderboard", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // Table model with placeholder (since it's just a prototype)
        DefaultTableModel model = new DefaultTableModel(
                new Object[][]{
                        {"player1", 10, 5},
                        {"player2", 8, 3},
                        {"player3", 6, 4}
                },
                new String[]{"Username", "Wins", "Losses"}
        );

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
