package gui.Go;

import gamelogic.GoGame.GoGame;
import gamelogic.GoGame.GoMove;
import gamelogic.Player;
import matchmaking.GameType;
import matchmaking.Match;

import javax.swing.*;
import java.awt.*;

public class GoGameGUI extends JFrame {

    private final int size = 9; // 9x9 board
    private JButton[][] cells;

    private GoGame game;
    private Player p1 = new Player();
    private Player p2 = new Player();

    private JLabel turnLabel;

    public GoGameGUI() {

        // Backend setup
        game = new GoGame(
                new Match(GameType.GOGAME, java.util.List.of()),
                GameType.GOGAME,
                java.util.List.of(p1, p2),
                size
        );
        game.initializeGame();

        // Window setup
        setTitle("Go Game");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Turn label
        turnLabel = new JLabel("Player 1's Turn (Black)");
        turnLabel.setFont(new Font("Arial", Font.BOLD, 22));
        turnLabel.setBounds(80, 40, 350, 40);
        add(turnLabel);

        // PASS button
        JButton passBtn = new JButton("PASS");
        passBtn.setBounds(80, 100, 150, 40);
        passBtn.addActionListener(e -> {
            game.makeMove(game.getCurrentPlayer(), new GoMove(true));
            updateTurnLabel();
            if (game.checkIfWon()) {
                JOptionPane.showMessageDialog(this, "Both players passed — Game Over.");
            }
        });
        add(passBtn);

        // Board Panel (grid of buttons)
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(size, size));
        boardPanel.setBounds(400, 80, 650, 650);
        boardPanel.setBackground(new Color(205, 170, 125)); // wood tone
        add(boardPanel);

        // Create buttons for the board
        cells = new JButton[size][size];

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                JButton btn = new JButton();
                btn.setOpaque(true);
                btn.setBackground(new Color(205, 170, 125));
                btn.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

                int row = r;
                int col = c;

                btn.addActionListener(e -> handleButtonClick(row, col));

                cells[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        setVisible(true);
    }

    // When a user clicks a cell
    private void handleButtonClick(int r, int c) {
        Player current = game.getCurrentPlayer();
        GoMove move = new GoMove(r, c);

        boolean ok = game.makeMove(current, move);

        if (!ok) {
            JOptionPane.showMessageDialog(this, "Illegal move");
            return;
        }

        updateBoard();
        updateTurnLabel();

        if (game.checkIfWon()) {
            JOptionPane.showMessageDialog(this, "Game finished!");
        }
    }

    // Update stones on the board
    private void updateBoard() {
        int[][] board = game.getBoardState();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                JButton btn = cells[r][c];

                if (board[r][c] == 1) {
                    // Black stone
                    btn.setIcon(new StoneIcon(Color.BLACK, 40));
                }
                else if (board[r][c] == 2) {
                    // Red stone
                    btn.setIcon(new StoneIcon(Color.RED, 40));
                }
                else {
                    btn.setIcon(null); // empty
                    btn.setBackground(new Color(205, 170, 125));
                }
            }
        }
    }

    // Updates the top-left label
    private void updateTurnLabel() {
        Player cur = game.getCurrentPlayer();
        if (cur == p1) {
            turnLabel.setText("Player 1's Turn (Black)");
        } else {
            turnLabel.setText("Player 2's Turn (Red)");
        }
    }


    // -----------------------------
    // CIRCLE ICON FOR GO STONES
    // -----------------------------
    private static class StoneIcon implements Icon {

        private final int size;
        private final Color color;

        public StoneIcon(Color color, int size) {
            this.color = color;
            this.size = size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            g.setColor(color);
            g.fillOval(x, y, size, size); // draw circle

            g.setColor(Color.DARK_GRAY);
            g.drawOval(x, y, size, size); // outline
        }

        @Override
        public int getIconWidth() { return size; }
        @Override
        public int getIconHeight() { return size; }
    }


    // Launcher
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GoGameGUI::new);
    }
}
