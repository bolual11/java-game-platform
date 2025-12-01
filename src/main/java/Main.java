import javax.swing.*;
import gui.Chess;
import gui.tictactoe.TicTacToe; // <- adjust this import to match your package

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String[] options = {"Chess", "Tic Tac Toe"};

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Which game do you want to play?",
                    "Select Game",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                // Open Chess frame
                new Chess();
            } else if (choice == 1) {
                // Open TicTacToe frame
                new TicTacToe();
            } else {
                // User closed dialog or pressed Esc
                System.exit(0);
            }
        });
    }
}
