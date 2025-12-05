package gui.Go;

import gamelogic.GoGame;
import gamelogic.GoMove;
import gamelogic.Player;
import matchmaking.GameType;
import matchmaking.Match;

import javax.swing.*;
import java.awt.*;

public class GoGameGUI extends JFrame {

    private JButton[][] cells;
    private JLabel currentPlayerLabel;
    private JPanel boardPanel;

    private final int size = 9; // 9x9 board for simplicity

    private GoGame game;
    private Player player1 = new Player();
    private Player player2 = new Player();

    public GoGameGUI() {

        // --- Setup game logic ---
        game = new GoGame(
                new Match(GameType.GOGAME, java.util.List.of()),          // empty match
                GameType.GOGAME,          // must exist in enum
                java.util.List.of(player1, player2),
                size
        );

        game.initializeGame();

        // --- Frame setup ---
        setTitle("Go Game");
        setSize(1400, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Player label like TicTacToe ---
        currentPlayerLabel = new JLabel("Player 1's Turn (Black)", SwingConstants.LEFT);
        currentPlayerLabel.setBounds(100, 50, 300, 50);
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(currentPlayerLabel);

        // --- PASS BUTTON ---
        JButton passBtn = new JButton("PASS");
        passBtn.setBounds(100, 120, 150, 40);
        passBtn.addActionListener(e -> {
            game.makeMove(game.getCurrentPlayer(), new GoMove(true));

            updateTurnLabel();

            if (game.checkIfWon()) {
                JOptionPane.showMessageDialog(this, "Both players passed. Game Over.");
            }
        });
        add(passBtn);

        // --- Board panel ---
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(size, size));
        boardPanel.setBounds(450, 100, 450, 450);
        add(boardPanel);

        cells = new JButton[size][size];

        // Font for stone display
        Font stoneFont = new Font("Arial", Font.BOLD, 20);

        // --- Create buttons ---
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                JButton btn = new JButton("");
                btn.setFont(stoneFont);

                int row = r;
                int col = c;

                btn.addActionListener(e -> handleMove(row, col));

                cells[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        setVisible(true);
    }

    private void handleMove(int r, int c) {

        Player current = game.getCurrentPlayer();
        GoMove move = new GoMove(r, c);

        boolean ok = game.makeMove(current, move);

        if (!ok) {
            JOptionPane.showMessageDialog(this, "Illegal Move");
            return;
        }

        updateBoard();
        updateTurnLabel();

        if (game.checkIfWon()) {
            JOptionPane.showMessageDialog(this, "Game finished!");
        }
    }

    private void updateBoard() {
        int[][] board = game.getBoardState();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                if (board[r][c] == 1) {
                    cells[r][c].setBackground(Color.BLACK);
                } else if (board[r][c] == 2) {
                    cells[r][c].setBackground(Color.WHITE);
                } else {
                    cells[r][c].setBackground(null);
                }
            }
        }
    }

    private void updateTurnLabel() {

        Player p = game.getCurrentPlayer();

        if (p == null) return;

        if (p == player1) {
            currentPlayerLabel.setText("Player 1's Turn (Black)");
        } else {
            currentPlayerLabel.setText("Player 2's Turn (White)");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GoGameGUI::new);
    }
}
