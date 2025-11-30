package gui.chess;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Chess extends JFrame implements ActionListener {

    public JPanel board;
    public JButton selected;
    public JPanel wDead;
    public JPanel bDead;
    public JLabel currentPiece;
    public int playerOne = 1;
    public int playerTwo = 2;
    public int currentTurn = 0;
    public int currentPlayer = 0;
    public JLabel turn;

    public Chess() {

        this.setSize(1400,900);
        this.setLayout(null);
        this.setTitle("Chess");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        board = new JPanel();
        board.setBounds(450, 100, 500, 500);
        this.add(board);
        board.setLayout(new GridLayout(8, 8));
        currentPiece = new JLabel("", SwingConstants.LEFT);
        currentPiece.setBounds(100, 100, 100, 100);
        this.add(currentPiece);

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

        currentTurn = playerOne;
        currentPlayer = playerOne;

        // turn = new JLabel("Player " + currentTurn + "'s Turn", SwingConstants.TOP);
        // this.add(turn);

        this.setVisible(true);

    }

    public boolean confirmTurn() {
        return currentPlayer == currentTurn;
    }

    public void switchTurn() {
        if (currentPlayer == 1) {
            currentPlayer = 2;
        } else {

        }
    }

    public void addPieceToBoard(String pieceName) {
        ImageIcon icon = new ImageIcon(getClass().getResource(pieceName));
        Image resize = icon.getImage();
        resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JButton space = new JButton(new ImageIcon(resize));
        icon = new ImageIcon(resize);
        space.setIcon(icon);

        space.addActionListener(e -> {
                if (confirmTurn()) {
                    String type = (String) space.getClientProperty("type");
                    if (selected == null) {
                        if (!type.equals("whitespace.png")) {
                            selected = space;
                            String currentType = (String) space.getClientProperty("type");
                            int underscoreIndex = currentType.indexOf('_');
                            currentType = currentType.substring(0, underscoreIndex).toUpperCase();
                            currentPiece.setText("Current: " + currentType);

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
                            currentPiece.setText("");


                        } else {

                            JButton dead = new JButton(space.getIcon());
                            dead.setOpaque(true);
                            dead.setContentAreaFilled(false);
                            dead.setBorderPainted(false);

                            String pieceType = (String) space.getClientProperty("type");
                            String deadType = pieceType.substring(type.length() - 5);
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
                            currentPiece.setText("");

                            if (pieceType.substring(0, 4).equalsIgnoreCase("king")) {
                                currentPiece.setText("Game over.");
                            }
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
