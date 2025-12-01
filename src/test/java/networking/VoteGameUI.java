package networking;
import javax.swing.*;

import java.awt.Color;
import java.awt.event.*;
import java.io.IOException;

public class VoteGameUI extends JFrame {

    // Make game from the NetSubject
    private static class VoteGame extends NetSubject {
        private int yesCount = 0;
        private int noCount = 0;
        private boolean votingClosed = false;

        public VoteGame(int port) {
            super(port);
        }

        @Override
        public void handleUpdate(ObserverConnection source, String message) {
            // record the vote if not closed
            if (!votingClosed)
                recordVote(message);

            // check if voting is complete
            votingComplete();

            // logging
            System.out.println("Handling update: " + message);
        }

        // record a vote
        private void recordVote(String vote) {
            if (vote.endsWith("YES")) {
                yesCount++;
            } else if (vote.endsWith("NO")) {
                noCount++;
            }
            int totalVotes = yesCount + noCount;
            String result = "Total votes: " + totalVotes;
            resultLabel.setText(vote);
            notify(result);
        }

        // voting is complete
        private void votingComplete() {
            // check total votes == total observers
            if (yesCount + noCount < numObservers()) {
                return; // not complete yet
            }
            votingClosed = true;
            String finalResult = "Final Result - YES: " + yesCount + " NO: " + noCount;
            notify(finalResult);
            resultLabel.setText(finalResult);
        }

        // reset voting
        public void resetVoting() {
            yesCount = 0;
            noCount = 0;
            votingClosed = false;
            notify("Voting restarted");
            resultLabel.setText("Voting restarted");
        }

        // UI elements
        private JLabel resultLabel;
    }

    // Main method to start multiple players
    public static void main(String[] args) throws IOException {
        VoteGameUI game = new VoteGameUI(9999);
        game.subject.start();
    }

    private JLabel resultLabel;
    private VoteGame subject;

    public VoteGameUI(int port) throws IOException {
        super("VOTE GAME");
        getContentPane().setBackground(new Color(200, 200, 60));
    
        subject = new VoteGame(port);

        // Vertical layout
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JButton resetButton = new JButton("RESET");
        resultLabel = new JLabel("Result: ");
        subject.resultLabel = resultLabel;

        // Center components horizontally
        resetButton.setAlignmentX(LEFT_ALIGNMENT);
        resultLabel.setAlignmentX(LEFT_ALIGNMENT);

        add(resetButton);
        add(resultLabel);

        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                subject.resetVoting();
            }
        });
    
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setVisible(true);
    }
}
