package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class Chess extends JFrame implements ActionListener {

    public JPanel board;
    public JButton selected;
    public JPanel wDead;
    public JPanel bDead;

    public Chess() {

        this.setSize(1400,900);
        this.setLayout(null);
        this.setTitle("Chess");
        board = new JPanel();
        board.setBounds(450, 100, 500, 500);
        this.add(board);
        board.setLayout(new GridLayout(8, 8));
        JLabel selected = new JLabel("", SwingConstants.LEFT);
        selected.setBounds(100, 100, 100, 100);
        this.add(selected);

        wDead = new JPanel();
        wDead.setBounds(300, 100, 100, 500);
        wDead.setLayout(new GridLayout(8, 2));
        this.add(wDead);

        bDead = new JPanel();
        bDead.setBounds(1000, 100, 100, 500);
        bDead.setLayout(new GridLayout(8, 2));
        this.add(bDead);

        addPieceToBoard("rook_b.png");
        addPieceToBoard("knight_b.png");
        addPieceToBoard("bishop_b.png");
        addPieceToBoard("queen_b.png");
        addPieceToBoard("king_b.png");
        addPieceToBoard("bishop_b.png");
        addPieceToBoard("knight_b.png");
        addPieceToBoard("rook_b.png");

        for (int pawnIter = 0; pawnIter < 8; pawnIter++) {
            addPieceToBoard("pawn_b.png");
        }

        for (int spaceIter = 0; spaceIter < 32; spaceIter++) {
            addPieceToBoard("whitespace.png");
        }

        for (int pawnIter = 0; pawnIter < 8; pawnIter++) {
            addPieceToBoard("pawn_w.png");
        }

        addPieceToBoard("rook_w.png");
        addPieceToBoard("knight_w.png");
        addPieceToBoard("bishop_w.png");
        addPieceToBoard("queen_w.png");
        addPieceToBoard("king_w.png");
        addPieceToBoard("bishop_w.png");
        addPieceToBoard("knight_w.png");
        addPieceToBoard("rook_w.png");

        this.setVisible(true);

    }

    public void addPieceToBoard(String pieceName) {
        ImageIcon icon = new ImageIcon(getClass().getResource(pieceName));
        Image resize = icon.getImage();
        resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JButton space = new JButton(new ImageIcon(resize));
        icon = new ImageIcon(resize);
        space.setIcon(icon);

        space.addActionListener(e -> {
                String type = (String) space.getClientProperty("type");
                if (selected == null) {
                    if (!type.equals("whitespace.png")) {
                        selected = space;
                        space.setBackground(Color.BLUE);
                    }
                } else {
                    if (type.equals("whitespace.png")) {
                        Icon tempIcon = selected.getIcon();
                        String tempType = (String) selected.getClientProperty("type");

                        selected.setIcon(space.getIcon());
                        selected.putClientProperty("type", space.getClientProperty("type"));

                        space.setIcon(tempIcon);
                        space.putClientProperty("type", tempType);

                        selected.setBackground(null);
                        selected = null;
                    } else {

                        JButton dead = new JButton(space.getIcon());
                        dead.setOpaque(true);
                        dead.setContentAreaFilled(false);
                        dead.setBorderPainted(false);

                        String pieceType = (String) space.getClientProperty("type");
                        String deadType = pieceType.substring(type.length() - 5);
                        System.out.println(deadType);
                        if (deadType.charAt(0) == 'w') {
                            wDead.revalidate();
                            wDead.repaint();
                            wDead.add(dead);
                        } else {
                            bDead.revalidate();
                            bDead.repaint();
                            bDead.add(dead);
                        }

                        space.setIcon(selected.getIcon());
                        space.putClientProperty("type", (String) selected.getClientProperty("type"));

                        ImageIcon clear = new ImageIcon(getClass().getResource("whitespace.png"));
                        Image clearResize = clear.getImage();
                        clearResize = clearResize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);

                        selected.setIcon(new ImageIcon(clearResize));
                        selected.putClientProperty("type", "whitespace.png");

                        selected.setBackground(null);
                        selected = null;

                        if (pieceType.substring(0, 4).equalsIgnoreCase("king")) {

                        }
                    }
                }
        });

        space.putClientProperty("type", pieceName);
        board.add(space);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
