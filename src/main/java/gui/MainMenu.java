package gui;

import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.User;
//import gui.chess.Chess;
import gui.Go.GoGameGUI;
import gui.chess.Chess;
import gui.tictactoe.TicTacToe;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;


// https://stackoverflow.com/questions/65331751/how-do-i-add-a-button-listener-in-java
// https://softwareengineering.stackexchange.com/questions/317495/when-should-i-extend-a-java-swing-class
// https://www.quora.com/What-is-the-difference-between-ActionListener-and-ItemListener-in-java-For-which-components-do-they-used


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
            String[] options = {"Chess", "Tic Tac Toe", "Go Game"};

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
                new Chess(db, auth, currentUser);
                this.dispose();// Chess constructor should setVisible(true)
            } else if (choice == 1) {
                // Open Tic Tac Toe window
                new TicTacToe(db, auth, currentUser);      // class already calls setVisible(true)
            }
            else{
                new GoGameGUI();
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

        // View Profile
        viewProfileBtn.addActionListener(e -> {
            new ViewProfile(currentUser, db).setVisible(true);
        });
        logoutBtn.addActionListener(e -> {
            this.dispose();
            JFrame login = new myFrame(auth, db);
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

            changeUsername.addActionListener(event -> {
                JFrame changeUsernameWindow = new JFrame("Create Account");
                changeUsernameWindow.setTitle("Change Username");
                changeUsernameWindow.setSize(300, 300);
                changeUsernameWindow.setLayout(null);
                JLabel currentUserLabel = new JLabel("New: ");
                currentUserLabel.setBounds(20, 30, 100, 30);
                changeUsernameWindow.add(currentUserLabel);
                JTextField currentUserField = new JTextField();
                currentUserField.setBounds(90, 30, 150, 30);
                changeUsernameWindow.add(currentUserField);
                JLabel newUser = new JLabel("Confirm: ");
                newUser.setBounds(20, 70, 100, 30);
                changeUsernameWindow.add(newUser);
                JTextField newUserField = new JTextField();
                newUserField.setBounds(90, 70, 150, 30);
                changeUsernameWindow.add(newUserField);

                JLabel userLabel = new JLabel("");
                userLabel.setBounds(90, 100, 200, 30);
                userLabel.setForeground(Color.BLACK); // you can change color
                changeUsernameWindow.add(userLabel);

                JButton changeButton2 = new JButton("Change Username");
                changeButton2.setBounds(90, 130, 150, 30);
                changeButton2.setPreferredSize(new Dimension(200, 30));

                changeUsernameWindow.add(changeButton2);
                changeButton2.addActionListener(event1 -> {
                    String currentUsername= currentUserField.getText();
                    String newUsername = newUserField.getText();
                    boolean update = currentUser.setUsername(newUsername);
                    if(!update || !Objects.equals(currentUsername, newUsername)){
                        userLabel.setText("Could not change Username");
                    }
                    else{
                        userLabel.setText("Successfully changed");
                        db.updateUser(currentUser);
                    }

                });
                changeUsernameWindow.setVisible(true);
            });

            changeEmail.addActionListener(event -> {
                JFrame changeEmailWindow = new JFrame("Create Account");
                changeEmailWindow.setTitle("Change Email");
                changeEmailWindow.setSize(300, 300);
                changeEmailWindow.setLayout(null);
                JLabel currentEmailLabel = new JLabel("Current: ");
                currentEmailLabel.setBounds(20, 30, 100, 30);
                changeEmailWindow.add(currentEmailLabel);
                JTextField currentEmailField = new JTextField();
                currentEmailField.setBounds(90, 30, 150, 30);
                changeEmailWindow.add(currentEmailField);
                JLabel newEmailLabel = new JLabel("New: ");
                newEmailLabel.setBounds(20, 70, 100, 30);
                changeEmailWindow.add(newEmailLabel);
                JTextField newEmailField = new JTextField();
                newEmailField.setBounds(90, 70, 150, 30);
                changeEmailWindow.add(newEmailField);

                JLabel emailLabel = new JLabel("");
                emailLabel.setBounds(90, 100, 200, 30);
                emailLabel.setForeground(Color.BLACK); // you can change color
                changeEmailWindow.add(emailLabel);

                JButton changeEmailButton2 = new JButton("Change Email");
                changeEmailButton2.setBounds(90, 130, 150, 30);
                changeEmailButton2.setPreferredSize(new Dimension(200, 30));

                changeEmailWindow.add(changeEmailButton2);
                changeEmailButton2.addActionListener(event1 -> {
                    String currentEmail= currentEmailField.getText();
                    String newEmail = newEmailField.getText();
                    boolean update = currentUser.setEmail(newEmail);
                    if(!update){
                        emailLabel.setText("Could not change Email");
                    }
                    else{
                        emailLabel.setText("Succesfully changed");
                        db.updateUser(currentUser);
                    }

                });
                changeEmailWindow.setVisible(true);
            });
            deleteAccount.addActionListener(event -> {
                db.deleteUser(currentUser.getUserId());
                this.dispose();
                JFrame loginWindow = new myFrame(auth, db);
            });







            newWindow.setVisible(true);



        });

        viewProfileBtn.addActionListener(event -> {
            JFrame profile = new ViewProfile(currentUser.getUsername(), currentUser.getEmail());

    });

        searchProfilesBtn.addActionListener(event -> {
            JFrame search = new Search(db);

        });
}}
