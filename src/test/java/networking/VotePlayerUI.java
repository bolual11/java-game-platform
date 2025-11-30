package networking;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;

public class VotePlayerUI extends JFrame {

    // Make player voter from the NetObserver
    private static class VotePlayer extends NetObserver {
        @Override
        public void handleNotification(String message) {
            resultLabel.setText(message);

            // re-enable buttons if voting restarted
            if (message.startsWith("Voting restarted")) {
                yesButton.setEnabled(true);
                noButton.setEnabled(true);
            }

            // logging
            System.out.println("VoteObserver received: " + message);
        }

        // UI elements
        private JButton yesButton;
        private JButton noButton;
        private JLabel resultLabel;
    }

    // Main method to start multiple players
    public static void main(String[] args) throws IOException {
        new VotePlayerUI("Alice", "localhost", 9999);
        new VotePlayerUI("Bob", "localhost", 9999);
        new VotePlayerUI("Charlie", "localhost", 9999);
    }

    private VotePlayer observer = new VotePlayer();

    public VotePlayerUI(String voterName, String host, int port) throws IOException {
        super(voterName);
        this.observer.attach(host, port);

        // Vertical layout
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        JButton yesButton = new JButton("YES");
        JButton noButton = new JButton("NO");
        JLabel resultLabel = new JLabel("Result: ");
        observer.yesButton = yesButton;
        observer.noButton = noButton;
        observer.resultLabel = resultLabel;

        // Center components horizontally
        yesButton.setAlignmentX(LEFT_ALIGNMENT);
        noButton.setAlignmentX(LEFT_ALIGNMENT);
        resultLabel.setAlignmentX(LEFT_ALIGNMENT);

        add(yesButton);
        add(noButton);
        add(resultLabel);

        yesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                observer.update(voterName + ":YES");
                yesButton.setEnabled(false);
                noButton.setEnabled(false);
            }
        });

        noButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                observer.update(voterName + ":NO");
                yesButton.setEnabled(false);
                noButton.setEnabled(false);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setVisible(true);
    }
}
