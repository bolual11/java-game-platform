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
        this.pack();
        this.setVisible(true);
}

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
