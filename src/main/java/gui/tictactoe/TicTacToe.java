package gui.tictactoe;

import gamelogic.GameStatus;
import gamelogic.Player;
import gamelogic.tictactoe.TicTacToeGame;
import gamelogic.tictactoe.TicTacToeMove;
import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gui.MainMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TicTacToe extends JFrame implements ActionListener {
    private final UserDatabaseStub db;
    private final AuthenticationManager auth;
    private final User currentUser;

    public JPanel board;
    public JButton[][] cells;
    public JLabel currentPlayerLabel;

    // Players and game logic
    private Player player1;
    private Player player2;
    private TicTacToeGame game;

    public TicTacToe(UserDatabaseStub db, AuthenticationManager auth, User currentUser) {

        // Chess Game Setup
        this.db = db;
        this.auth = auth;
        this.currentUser = currentUser;

        // Frame settings
        this.setSize(1400, 900);
        this.setLayout(null);
        this.setTitle("Tic Tac Toe");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set up players and game logic
        player1 = new Player();
        player2 = new Player();

        List<Player> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        game = new TicTacToeGame(null, players);
        game.initializeGame();

        // Current player label
        currentPlayerLabel = new JLabel("Player 1's Turn (X)", SwingConstants.LEFT);
        currentPlayerLabel.setBounds(100, 50, 300, 50);
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        this.add(currentPlayerLabel);

        // Board panel
        board = new JPanel();
        board.setBounds(450, 100, 300, 300);
        board.setLayout(new GridLayout(3, 3));
        this.add(board);

        // Initialize cells
        cells = new JButton[3][3];
        Font cellFont = new Font("Arial", Font.BOLD, 60);

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton btn = new JButton("");
                btn.setFont(cellFont);
                btn.addActionListener(this);
                cells[row][col] = btn;
                board.add(btn);
            }
        }

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        // Find which cell was clicked
        int row = -1;
        int col = -1;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c] == clicked) {
                    row = r;
                    col = c;
                    break;
                }
            }
        }

        // If not found for some reason, do nothing
        if (row == -1 || col == -1) {
            return;
        }

        // Ignore if already filled
        if (!clicked.getText().equals("")) {
            return;
        }

        // Get the current player from the game logic
        Player current = game.getCurrentPlayer();

        // Decide symbol based on which player it is
        char symbol = (current == player1) ? 'X' : 'O';

        // Create a move and ask the logic to make it
        TicTacToeMove move = new TicTacToeMove(row, col, symbol);
        boolean success = game.makeMove(current, move);

        if (!success) {
            // Move was invalid, do nothing
            return;
        }

        // Update the button text on the board
        clicked.setText(String.valueOf(symbol));

        // Check if the game is finished (win or draw)
        if (game.getGameStatus() == GameStatus.FINISHED) {
            Player winner = game.getWinner();

            if (winner != null) {
                // Highlight winning line
                for (int[] pos : game.getWinningLine()) {
                    int wr = pos[0];
                    int wc = pos[1];
                    cells[wr][wc].setBackground(Color.GREEN);
                }

                String winnerName = (winner == player1) ? "Player 1 (X)" : "Player 2 (O)";
                JOptionPane.showMessageDialog(this, winnerName + " wins!");
            } else {
                JOptionPane.showMessageDialog(this, "It is a draw.");
            }
            JFrame won = new JFrame();
            won.setLayout(null);
            won.setSize(200,200);
            won.setTitle("Return to Menu");
            JLabel winner1 = new JLabel("Game Over!");
            winner1.setBounds(60, 20, 100, 50);
            won.setLocationRelativeTo(null);
            won.add(winner1);
            JButton returnMenu = new JButton("Return to Menu");
            returnMenu.setBounds(20, 55, 150, 30);
            won.add(returnMenu);
            returnMenu.addActionListener(event -> {
                JFrame menu = new MainMenu(auth, db, currentUser);
                this.dispose();
                won.dispose();
            });


            won.setVisible(true);

            // Disable all cells after game ends
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    cells[r][c].setEnabled(false);
                }
            }

            return;
        }

        // Game is not finished. The game logic has already switched turns.
        Player next = game.getCurrentPlayer();

        if (next == player1) {
            currentPlayerLabel.setText("Player 1's Turn (X)");
        } else {
            currentPlayerLabel.setText("Player 2's Turn (O)");
        }
    }


}
