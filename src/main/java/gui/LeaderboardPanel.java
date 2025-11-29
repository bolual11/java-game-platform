package gui;

import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.GameStats;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Supplier;

public class LeaderboardPanel extends JPanel {

    private final JTable table = new JTable();
    private final JComboBox<String> gameFilter = new JComboBox<>(new String[]{"All", "TicTacToe", "Chess", "Go"});
    private final JLabel message = new JLabel(" ", SwingConstants.LEFT);

    public LeaderboardPanel(Supplier<List<Row>> loader) {
        setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Game:"));
        top.add(gameFilter);
        JButton refresh = new JButton("Refresh");
        top.add(refresh);
        add(top, BorderLayout.NORTH);

        table.setModel(new LeaderboardModel(List.of()));
        add(new JScrollPane(table), BorderLayout.CENTER);

        message.setForeground(new Color(160, 0, 0));
        add(message, BorderLayout.SOUTH);

        refresh.addActionListener(e -> {
            try {
                String filter = (String) gameFilter.getSelectedItem();
                List<Row> rows = loader.get();           // get all rows from service
                if (!"All".equals(filter)) {
                    rows = rows.stream().filter(r -> filter.equals(r.gameType)).toList();
                }
                if (rows.isEmpty()) {
                    message.setText("Leaderboard will update when games are completed.");
                } else {
                    message.setText(" ");
                }
                table.setModel(new LeaderboardModel(rows));
            } catch (Exception ex) {
                message.setText("Unable to load leaderboard. Please try again later.");
            }
        });
    }

    /* --- data model --- */
    public record Row(int rank, String username, int rating, String gameType) {}

    private static class LeaderboardModel extends AbstractTableModel {
        private final List<Row> rows;
        private final String[] cols = {"Rank", "Username", "Rating", "Game"};

        LeaderboardModel(List<Row> rows) { this.rows = rows; }
        public int getRowCount() { return rows.size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int c){ return cols[c]; }
        public Object getValueAt(int r, int c){
            Row x = rows.get(r);
            return switch (c) {
                case 0 -> x.rank();
                case 1 -> x.username();
                case 2 -> x.rating();
                case 3 -> x.gameType();
                default -> "";
            };
        }
    }
}
