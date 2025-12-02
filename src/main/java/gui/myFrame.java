package gui;

import gameplatform.profile_and_authentication.*;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserSession;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// For login screen
public class myFrame extends JFrame implements ActionListener {
    public static UserDatabaseStub db = new UserDatabaseStub();
    public static AuthenticationManager authManager = new AuthenticationManager(db);
    public myFrame(){



        this.setSize(1400,900);
        this.setTitle("Online Game Player");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        JLabel titleLabel = new JLabel("STEAM 2.0");
        titleLabel.setBounds(650, 50, 200, 30);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        this.add(titleLabel);

        JLabel loginLabel = new JLabel("");
        loginLabel.setBounds(650, 520, 300, 30);
        loginLabel.setFont(loginLabel.getFont().deriveFont(Font.BOLD));

        JTextField userNameField = new JTextField();
        userNameField.setBounds(650, 350, 200, 30);
        JTextField passwordField = new JTextField();
        passwordField.setBounds(650, 385, 200, 30);
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(580, 350, 100, 30);
        this.add(userLabel);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(580, 385, 100, 30);
        this.add(passwordLabel);

        JButton login = new JButton("Login");
        login.setBounds(650, 420, 100, 30);
        userNameField.setPreferredSize(new Dimension(200, 30));
        login.addActionListener(this);
        this.add(login);
        this.add(userNameField);
        this.add(passwordField);
        login.addActionListener(e -> {
            String username = userNameField.getText();
            String password = passwordField.getText();

            UserSession session = authManager.login(username, password);

            if (session == null) {
                loginLabel.setForeground(Color.RED);
                loginLabel.setText("Invalid username or password");
            } else {
                loginLabel.setForeground(Color.GREEN.darker());
                loginLabel.setText("Login successful!");

                // open main menu
                JFrame menu = new MainMenu(authManager, db, db.getUserByUsername(username));
                menu.setVisible(true);

                // close the login window
                this.dispose();
            }




        });
        JLabel createAccountLabel = new JLabel("OR");
        createAccountLabel.setBounds(650, 450, 100, 30);
        this.add(createAccountLabel);

        JButton create = new JButton("Create an Account");
        create.setBounds(650, 480, 200, 30);
        userNameField.setPreferredSize(new Dimension(200, 30));
        create.addActionListener(this);
        this.add(create);

        create.addActionListener(e -> {

            // Create and show a new window
            JFrame newWindow = new JFrame("Create Account");
            newWindow.setSize(400, 400);
            newWindow.setLayout(null);

            JLabel register = new JLabel("Register your Account ");
            register.setBounds(145, 10, 150, 30);
            newWindow.add(register);
            JLabel usernameLabel = new JLabel("Username: ");
            usernameLabel.setBounds(20, 100, 100, 30);
            newWindow.add(usernameLabel);

            JTextField userField = new JTextField();
            userField.setBounds(90, 100, 200, 30);
            newWindow.add(userField);

            JLabel setPasswordLabel = new JLabel("Password: ");
            setPasswordLabel.setBounds(20, 130, 100, 30);
            newWindow.add(setPasswordLabel);

            JTextField setPasswordField = new JTextField();
            setPasswordField.setBounds(90, 130, 200, 30);
            newWindow.add(setPasswordField);

            JLabel emailLabel = new JLabel("Email: ");
            emailLabel.setBounds(20, 160, 100, 30);
            newWindow.add(emailLabel);

            JTextField emailField = new JTextField();
            emailField.setBounds(90, 160, 200, 30);
            newWindow.add(emailField);

            JLabel messageLabel = new JLabel("");
            messageLabel.setBounds(90, 190, 300, 30);
            messageLabel.setForeground(Color.BLACK); // you can change color
            newWindow.add(messageLabel);

            JButton registerButton = new JButton("Register Account");
            registerButton.setBounds(90, 230, 200, 30);
            registerButton.setPreferredSize(new Dimension(200, 30));
            registerButton.addActionListener(this);
            newWindow.add(registerButton);
            registerButton.addActionListener(event -> {
                String username = userField.getText();
                String password = setPasswordField.getText();
                String email = emailField.getText();
                try {
                    authManager.register(username,password,email);
                    messageLabel.setText("Account created successfully!");

                } catch (IllegalArgumentException ex) {

                    // If an exception is thrown -> show the error message
                    messageLabel.setForeground(Color.RED);
                    messageLabel.setText(ex.getMessage());
                }

                    });


            newWindow.setVisible(true);






        });


        this.add(loginLabel);
        this.setVisible(true);
}

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
