package gui;

import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;

import javax.swing.*;

public class Search extends JFrame {

    public Search(UserDatabaseStub db) {
        setTitle("Search");
        setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JTextField searchField = new JTextField();
        searchField.setBounds(0, 0, 500, 30);
        this.add(searchField);
        this.setVisible(true);

        JButton searchButton = new JButton();
        searchButton.setText("Search");
        searchButton.setBounds(190, 50, 100, 30);

        JLabel name = new JLabel("NAME");
        name.setBounds(90, 80, 100, 30);

        JLabel email = new JLabel("EMAIL");
        email.setBounds(320, 80, 70, 30);


        JLabel nameDisplay = new JLabel("");
        nameDisplay.setBounds(90, 110, 100, 30);

        JLabel emailDisplay = new JLabel("");
        emailDisplay.setBounds(320, 110, 150, 30);

        this.add(emailDisplay);
        this.add(nameDisplay);
        this.add(email);
        this.add(name);
        this.add(searchButton);

        searchButton.addActionListener(e -> {
            String username = searchField.getText();
            User user = db.getUserByUsername(username);
            if (user == null) {
                // Do nothing
                return;
            }
            nameDisplay.setText(user.getUsername());
            emailDisplay.setText(user.getEmail());
        });





    }

    public Search(User currentUser, UserDatabaseStub db) {
    }
}