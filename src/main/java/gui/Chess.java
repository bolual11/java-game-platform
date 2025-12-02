package gui;

import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserProfile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Chess extends JFrame implements ActionListener {

    public JPanel board;
    public JButton selected;
    public JPanel wDead;
    public JPanel bDead;
    public JLabel currentPiece;
    public List<UserProfile> players;
    public UserProfile playerOne;
    public UserProfile playerTwo;
    public UserProfile currentTurn;
    public JLabel turn;

    public Chess() {

        List<UserProfile> users = List.of(
                new UserProfile(new User("player1", "pass1_hash", "p1@test.com")),
                new UserProfile(new User("player2", "pass2_hash", "p2@test.com"))
        );

        players = users;
        playerOne = players.get(0);
        playerTwo = players.get(1);
        currentTurn = playerOne;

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

        turn = new JLabel(playerOne.getDisplayName() + "'s Turn", SwingConstants.LEFT);
        turn.setBounds(650, 50, 300, 30);
        this.add(turn);
        this.setVisible(true);

    }

    public void rotateBoard() {

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                int indexOfSpace = row * 8 + col;
                int indexOfParallel = (8 - row - 1) * 8 + (8 - col - 1);

                if (indexOfSpace < indexOfParallel) {
                    JButton spaceButton = (JButton) board.getComponent(indexOfSpace);
                    JButton parallelButton = (JButton) board.getComponent(indexOfParallel);

                    Icon tempSymbol = spaceButton.getIcon();
                    String tempType = (String) spaceButton.getClientProperty("type");

                    spaceButton.setIcon(parallelButton.getIcon());
                    spaceButton.putClientProperty("type", parallelButton.getClientProperty("type"));

                    parallelButton.setIcon(tempSymbol);
                    parallelButton.putClientProperty("type", tempType);
                }
            }
        }

        board.revalidate();
        board.repaint();

    }

    public void switchTurn(UserProfile current) {
        if (current.equals(playerOne)) {
            rotateBoard();
            turn.setText(playerTwo.getDisplayName() + "'s Turn");
            currentTurn = playerTwo;
        } else {
            rotateBoard();
            turn.setText(playerOne.getDisplayName() + "'s Turn");
            currentTurn = playerOne;
        }
    }

    public boolean validSelection(JButton piece) {
        String type = (String) piece.getClientProperty("type");
        String typeEnding = type.substring(type.length() - 5);

        if (typeEnding.charAt(0) == 'w' && currentTurn == playerOne) {
            return true;
        } else if (typeEnding.charAt(0) == 'b' && currentTurn == playerTwo) {
            return true;
        }

        return false;

    }

    public void addPieceToBoard(String pieceName) {
        ImageIcon icon = new ImageIcon(getClass().getResource(pieceName));
        Image resize = icon.getImage();
        resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JButton space = new JButton(new ImageIcon(resize));
        icon = new ImageIcon(resize);
        space.setIcon(icon);

        space.addActionListener(e -> {
            {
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
                        if (validSelection(selected)) {
                            Icon tempIcon = selected.getIcon();
                            String tempType = (String) selected.getClientProperty("type");

                            selected.setIcon(space.getIcon());
                            selected.putClientProperty("type", space.getClientProperty("type"));

                            space.setIcon(tempIcon);
                            space.putClientProperty("type", tempType);

                            selected.setBackground(null);
                            selected = null;
                            currentPiece.setText("");
                            switchTurn(currentTurn);
                        }

                    } else {

                        if (validSelection(space)) {
                            selected.setBackground(null);

                            selected = space;

                            String currentType = (String) space.getClientProperty("type");
                            int underscoreIndex = currentType.indexOf('_');
                            currentType = currentType.substring(0, underscoreIndex).toUpperCase();
                            currentPiece.setText("Current: " + currentType);

                            space.setBackground(Color.BLUE);
                        }

                        else if (validSelection(selected)) {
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
                                turn.setText("Game over.");
                                currentPiece.setText("");
                            }

                            switchTurn(currentTurn);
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
