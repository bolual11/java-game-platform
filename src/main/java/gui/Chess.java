package gui;

import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.GameStats;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.function.Supplier;

public class Chess extends JFrame implements ActionListener {

    public Chess() {

        this.setSize(1400,900);
        this.setLayout(null);
        this.setTitle("Chess");
        JPanel board = new JPanel();
        board.setBounds(450, 100, 500, 500);
        this.add(board);
        board.setLayout(new GridLayout(8, 8));
        JLabel selected = new JLabel("", SwingConstants.LEFT);
        selected.setBounds(100, 100, 100, 100);
        this.add(selected);
        for (int rowIter = 0; rowIter < 8; rowIter++) {
            for (int colIter = 0; colIter < 8; colIter++) {
                JButton space = new JButton();
                if ((rowIter + colIter) % 2 == 0) {
                    space.setBackground(Color.WHITE);
                } else {
                    space.setBackground(Color.BLACK);
                }

                space.addActionListener(e -> {
                    selected.setText("Lol1");
                });

                board.add(space);

            }
        }
        board.setVisible(true);

        this.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
