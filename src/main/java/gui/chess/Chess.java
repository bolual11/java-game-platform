package gui.chess;

import gamelogic.Player;
import gamelogic.chess.Bishop;
import gamelogic.chess.ChessGame;
import gamelogic.chess.Position;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserProfile;
import matchmaking.GameType;
import matchmaking.Match;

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
    public List<Player> players;
    public Player playerOne;
    public Player playerTwo;
    public Player currentTurn;
    public JLabel turn;

    public Chess() {

        Player white = new Player();
        Player black = new Player();

        players = List.of(white, black);
        playerOne = players.get(0);
        playerTwo = players.get(1);
        currentTurn = playerOne;

        this.setSize(1400, 900);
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

        ChessGame chessMatch = new ChessGame(new Match(GameType.CHESS, ), players);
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

    public JButton getButton(int row, int col) {
        return (JButton) board.getComponent(row * 8 + col);
    }

    public void setPossibleDeath(JButton space) {
        String pieceType = (String) space.getClientProperty("type");
        int underscoreIndex = pieceType.indexOf('_');
        String isolatedType = pieceType.substring(0, underscoreIndex);
        String colorType = pieceType.substring(underscoreIndex+1);
        ImageIcon deathIcon = null;

        if (isolatedType.equalsIgnoreCase("king")) {
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_king_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_king_w.png"));
            }
        } else if (isolatedType.equalsIgnoreCase("queen")){
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_queen_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_queen_w.png"));
            }
        } else if (isolatedType.equalsIgnoreCase("bishop")){
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_bishop_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_bishop_w.png"));
            }
        } else if (isolatedType.equalsIgnoreCase("rook")){
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_rook_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_rook_w.png"));
            }
        } else if (isolatedType.equalsIgnoreCase("knight")){
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_knight_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_knight_w.png"));
            }
        } else if (isolatedType.equalsIgnoreCase("pawn")){
            if (colorType.equalsIgnoreCase("b")) {
                deathIcon = new ImageIcon(getClass().getResource("d_pawn_b.png"));
            } else {
                deathIcon = new ImageIcon(getClass().getResource("d_pawn_w.png"));
            }
        }

        Image deathResize = deathIcon.getImage();
        deathResize = deathResize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        space.setIcon(new ImageIcon(deathResize));

        board.revalidate();
        board.repaint();
    }


    public void addPieceToBoard(String pieceName) {
        ImageIcon icon = new ImageIcon(getClass().getResource(pieceName));
        Image resize = icon.getImage();
        resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JButton space = new JButton(new ImageIcon(resize));

        int spaceCount = board.getComponentCount();

        space.putClientProperty("row", spaceCount/8);
        space.putClientProperty("col", spaceCount%8);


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

                        space.setBackground(Color.CYAN);

                        Position currentPos = new Position((Integer) selected.getClientProperty("row"), (Integer) selected.getClientProperty("col"));

                        if (currentType.equalsIgnoreCase("BISHOP")) {
                            Bishop bishop = new Bishop("black", currentPos);
                            List<Position> possibleMoves = bishop.moves(currentPos);

                            for (Position pos: possibleMoves) {
                                JButton possibleSpace = getButton(pos.getRow(), pos.getColumn());
                                if (possibleSpace.getClientProperty("type").equals("whitespace.png")) {
                                    possibleSpace.setBackground(Color.CYAN);
                                } else {
                                    setPossibleDeath(possibleSpace);
                                }
                            }

                        }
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
                        } else if (validSelection(selected)) {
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