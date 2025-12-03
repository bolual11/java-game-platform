package gui;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.User;
import gui.chess.Chess;
import gui.tictactoe.TicTacToe;

import javax.swing.*;
import java.awt.*;

// For everything other than login screen
// NEed to link to myFrame
public class MainMenu extends JFrame {

    private final AuthenticationManager auth;
    private final UserDatabaseStub db;
    private final User currentUser;

    public MainMenu(AuthenticationManager auth, UserDatabaseStub db, User currentUser) {
        this.auth = auth;
        this.db = db;
        this.currentUser = currentUser;

        setTitle("Main Menu");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));

        JButton joinMatchBtn = new JButton("Join Match");

        joinMatchBtn.addActionListener(e -> {
            String[] options = {"Chess", "Tic Tac Toe"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Which game do you want to play?",
                    "Select Game",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                // Open Chess window
                new Chess();          // Chess constructor should setVisible(true)
            } else if (choice == 1) {
                // Open Tic Tac Toe window
                new TicTacToe();      // your class already calls setVisible(true)
            }
            // If user closes dialog (choice == -1): do nothing
        });


        JButton leaderboardBtn = new JButton("View Leaderboard");
        leaderboardBtn.addActionListener(e -> {
            JFrame f = new JFrame("Leaderboard");
            f.setSize(600, 400);
            f.setLocationRelativeTo(this);
            f.add(new LeaderboardPanel()); // should fix row error
            f.setVisible(true);
        });

        JButton viewProfileBtn = new JButton("View Profile");
        JButton searchProfilesBtn = new JButton("Search Profiles");
        JButton manageAccountBtn = new JButton("Manage Account");
        JButton logoutBtn = new JButton("Logout");

        panel.add(joinMatchBtn);
        panel.add(leaderboardBtn);
        panel.add(viewProfileBtn);
        panel.add(searchProfilesBtn);
        panel.add(manageAccountBtn);
        panel.add(logoutBtn);

        add(panel);
        this.setVisible(true);

        // View Profile:
        viewProfileBtn.addActionListener(e -> {
            new ViewProfile(currentUser, db).setVisible(true);
        });
        logoutBtn.addActionListener(e -> {
            this.dispose();
            JFrame login = new myFrame();
        });
        manageAccountBtn.addActionListener(e -> {
            JFrame newWindow = new JFrame("Manage Account");
            newWindow.setSize(400, 400);
            JPanel manage = new JPanel(new GridLayout(0, 1, 10, 10));
            JButton changePassword = new JButton("Change Password");
            JButton changeEmail = new JButton("Change Email");
            JButton changeUsername = new JButton("Change Username");
            JButton deleteAccount = new JButton("Delete Account");
            manage.add(changePassword);
            manage.add(changeEmail);
            manage.add(changeUsername);
            manage.add(deleteAccount);
            newWindow.add(manage);
            newWindow.setLocationRelativeTo(null);
            changePassword.addActionListener(ev -> {
                JFrame changePasswordWindow = new JFrame("Create Account");
                changePasswordWindow.setTitle("Change Password");
                changePasswordWindow.setSize(300, 300);
                changePasswordWindow.setLayout(null);
                JLabel current = new JLabel("Current: ");
                current.setBounds(20, 30, 100, 30);
                changePasswordWindow.add(current);
                JTextField currentField = new JTextField();
                currentField.setBounds(90, 30, 150, 30);
                changePasswordWindow.add(currentField);
                JLabel newPassword = new JLabel("New: ");
                newPassword.setBounds(20, 70, 100, 30);
                changePasswordWindow.add(newPassword);
                JTextField newPassField = new JTextField();
                newPassField.setBounds(90, 70, 150, 30);
                changePasswordWindow.add(newPassField);

                JLabel passwordLabel = new JLabel("");
                passwordLabel.setBounds(90, 100, 200, 30);
                passwordLabel.setForeground(Color.BLACK); // you can change color
                changePasswordWindow.add(passwordLabel);

                JButton changeButton = new JButton("Change Password");
                changeButton.setBounds(90, 130, 150, 30);
                changeButton.setPreferredSize(new Dimension(200, 30));

                changePasswordWindow.add(changeButton);
                changeButton.addActionListener(event -> {
                    String currentPass = currentField.getText();
                    String newPass = newPassField.getText();
                    boolean changed = auth.changePassword(currentUser.getUsername(), currentPass, newPass);
                    if(!changed){
                        passwordLabel.setText("Could not change Password");
                    }
                    else{
                        passwordLabel.setText("Password Changed");
                    }
                });

                changePasswordWindow.setLocationRelativeTo(null);
                changePasswordWindow.setVisible(true);
            });

            newWindow.setVisible(true);



        });

        viewProfileBtn.addActionListener(e -> {
            JFrame profile = new ViewProfile(currentUser.getUsername(), currentUser.getEmail());
        });
    }
}
