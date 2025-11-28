package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class myFrame extends JFrame implements ActionListener {
    public myFrame(){

        this.setSize(1400,900);
        this.setTitle("Online Game Player");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        JLabel titleLabel = new JLabel("STEAM 2.0");
        titleLabel.setBounds(650, 50, 200, 30);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 30));
        this.add(titleLabel);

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
            userNameField.setText("Button clicked!");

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
            newWindow.setLayout(new FlowLayout());
            newWindow.add(new JLabel("Hello! This is a new window."));
            newWindow.setVisible(true);

        });

        this.pack();
        this.setVisible(true);
}

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
