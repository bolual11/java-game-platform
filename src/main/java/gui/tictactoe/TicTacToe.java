package gui.tictactoe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe extends JFrame implements ActionListener {

    public JPanel board;
    public JButton[][] cells;
    public JLabel currentPlayerLabel;

    public int playerOne = 1;   // X
    public int playerTwo = 2;   // O
    public int currentTurn = 0;

    public TicTacToe() {

        // Frame settings (similar to Chess)
        this.setSize(1400, 900);
        this.setLayout(null);
        this.setTitle("Tic Tac Toe");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Current player label (like currentPiece in Chess)
        currentPlayerLabel = new JLabel("Player 1's Turn (X)", SwingConstants.LEFT);
        currentPlayerLabel.setBounds(100, 50, 300, 50);
        currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        this.add(currentPlayerLabel);

        // Board panel (similar positioning style)
        board = new JPanel();
        board.setBounds(450, 100, 300, 300); // centered-ish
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

        // Set starting player
        currentTurn = playerOne;

        this.setVisible(true);
    }

    public void switchTurn() {
        if (currentTurn == playerOne) {
            currentTurn = playerTwo;
            currentPlayerLabel.setText("Player 2's Turn (O)");
        } else {
            currentTurn = playerOne;
            currentPlayerLabel.setText("Player 1's Turn (X)");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        // Ignore if already filled
        if (!clicked.getText().equals("")) {
            return;
        }

        // Place mark based on current player
        if (currentTurn == playerOne) {
            clicked.setText("X");
        } else {
            clicked.setText("O");
        }

        // For now: no win logic, just alternate turns
        switchTurn();
    }

    // Quick main method to run it standalone
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToe::new);
    }
}
