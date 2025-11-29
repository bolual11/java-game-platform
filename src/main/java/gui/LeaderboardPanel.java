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

    public <Row> LeaderboardPanel(Supplier<List<Row>> loader) {
        setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Game:"));
        top.add(gameFilter);
        JButton refresh = new JButton("Refresh");
        top.add(refresh);
        add(top, BorderLayout.NORTH);


}}
