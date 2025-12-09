package gui.chess;

import gamelogic.Player;
import gamelogic.chess.*;
import gameplatform.profile_and_authentication.AuthenticationManager;
import gameplatform.profile_and_authentication.User;
import gameplatform.profile_and_authentication.UserDatabaseStub;
import gameplatform.profile_and_authentication.UserProfile;
import gui.MainMenu;
import gui.myFrame;
import matchmaking.GameType;
import matchmaking.Match;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class Chess extends JFrame implements ActionListener {


    private final UserDatabaseStub db;
    private final AuthenticationManager auth;
    private final User currentUser;
    private JPanel board;
    private JButton selected;
    private JPanel wDead;
    private JPanel bDead;
    private JLabel currentPiece;
    private List<Player> players;
    private JLabel promoteMsg;
    private Player playerOne;
    private Player playerTwo;
    private Player currentTurn;
    private JLabel turn;
    private ChessGame chessMatch;
    private boolean promotion = false;
    private boolean gameComplete = false;
    private ChessPiece toPromote;
    private Position promotionPosition;
    private HashMap<Player, String> playerNames = new HashMap<>();

    public Chess(UserDatabaseStub db, AuthenticationManager auth, User currentUser) {

        // Chess Game Setup
        this.db = db;
        this.auth = auth;
        this.currentUser = currentUser;

        Player white = new Player();
        Player black = new Player();

        players = List.of(white, black);
        playerOne = players.get(0);
        playerTwo = players.get(1);
        currentTurn = playerOne;

        List<UserProfile> users = List.of(
                new UserProfile(new User("player1", "pass1_hash", "p1@test.com")),
                new UserProfile(new User("player2", "pass2_hash", "p2@test.com"))
        );

        playerNames.put(players.get(0), users.get(0).getDisplayName());
        playerNames.put(players.get(1), users.get(1).getDisplayName());

        // Board Setup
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

        // White Dead Panel Setup
        wDead = new JPanel();
        wDead.setBounds(300, 100, 100, 500);
        wDead.setLayout(new GridLayout(8, 2));
        this.add(wDead);

        // Black Dead Panel Setup
        bDead = new JPanel();
        bDead.setBounds(1000, 100, 100, 500);
        bDead.setLayout(new GridLayout(8, 2));
        this.add(bDead);


        chessMatch = new ChessGame(new Match(GameType.CHESS, users), players);

        // Turn and Promote Setup
        turn = new JLabel(playerNames.get(chessMatch.getCurrentPlayer()) + "'s Turn", SwingConstants.LEFT);
        turn.setBounds(50, 50, 100, 100);
        this.add(turn);

        promoteMsg = new JLabel("", SwingConstants.LEFT);
        promoteMsg.setBounds(450, 620, 500, 50);
        this.add(promoteMsg);

        // game start
        chessMatch.initializeGame();
        boardRefresh();

        this.setVisible(true);

    }

    public void boardRefresh() {

        // if the board has components on it, remove them
        if (board.getComponentCount() > 0) {
            board.removeAll();
            board.revalidate();
            board.repaint();
        }

        // get the current board from backend and add it to GUI
        ChessPiece[][] board = chessMatch.getPieceBoard();

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                ChessPiece piece = board[row][col];
                addPieceToBoard(piece);
            }
        }
    }

    // if the piece belongs to the current player, return true
    public boolean isUserColor(ChessPiece piece) {
        if (chessMatch.getCurrentPlayer() == players.get(0)) {
            return piece.getColor().equals("white");
        } else {
            return piece.getColor().equals("black");
        }
    }

    public void highlightMoves(ChessPiece spaceType) {
        ChessPiece originalPiece = (ChessPiece) selected.getClientProperty("type");
        Position originalPos = originalPiece.getPosition();

        List<Position> possibleMoves = spaceType.moves(spaceType.getPosition(), chessMatch.getPieceBoard());

        // for every possible move a piece can make, highlight it on the board
        for (Position pos: possibleMoves) {
            if (chessMatch.validateMove(new ChessMove(originalPos, pos))) {
                JButton possibleSpace = (JButton) board.getComponent(pos.getRow() * 8 + pos.getColumn());

                ImageIcon highlight;
                ChessPiece possiblePiece = (ChessPiece) possibleSpace.getClientProperty("type");
                if (possiblePiece != null) {
                    // if the piece can capture another, show it with a death sprite
                    highlight = new ImageIcon(getClass().getResource("/" + possiblePiece.getDeathSprite()));
                } else {
                    // if a piece can move to another square, highlight it cyan
                    highlight = new ImageIcon(getClass().getResource("/highlight.png"));
                }

                // set the desired icon to the space
                Image highlightResize = highlight.getImage();
                highlightResize = highlightResize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                Icon highlightIcon = new ImageIcon(highlightResize);
                possibleSpace.setIcon(highlightIcon);
            }
        }
    }

    public boolean promotionAvailable (String pieceColor) {
        JPanel chosenPanel;

        // set the dead piece panel depending on the color of the piece
        if (pieceColor.equals("white")) {
            chosenPanel = wDead;
        } else {
            chosenPanel = bDead;
        }

        // for every button in the chosen death panel, check if there is a promotable piece on it
        for (Component space: chosenPanel.getComponents()) {
            JButton spaceButton = (JButton) space;

            ChessPiece deadPiece = (ChessPiece) spaceButton.getClientProperty("type");
            Character promotionChar = (Character) spaceButton.getClientProperty("promotion");

            if (promotionChar != null && deadPiece.getColor().equals(pieceColor)) {
                return true;
            }
        }
        return false;
    }

    public void addToDeaths(ChessPiece piece, JButton deathSpace) {
        piece.capture();

        // if a piece can be promoted off the death board, flag it
        deathSpace.putClientProperty("type", piece);
        if (!(piece instanceof Pawn) && !(piece instanceof King)) {
            if (piece instanceof Bishop) {
                deathSpace.putClientProperty("promotion", 'B');
            } else if (piece instanceof Knight) {
                deathSpace.putClientProperty("promotion", 'N');
            } else if (piece instanceof Queen) {
                deathSpace.putClientProperty("promotion", 'Q');
            } else if (piece instanceof Rook) {
                deathSpace.putClientProperty("promotion", 'R');
            }
        }

        // button actions
        deathSpace.addActionListener(e -> {

            // only let the death buttons have function when there is a current promotion ongoing
            if (promotion) {

                ChessPiece deadPiece = (ChessPiece) deathSpace.getClientProperty("type");

                // if the dead piece chosen is a different color than the pawn, do not promote
                if (!deadPiece.getColor().equals(toPromote.getColor())) {
                    return;
                }

                // if the piece chosen is the same color as the pawn, promote the pawn
                if ((deathSpace.getParent() == wDead && toPromote.getColor().equals("white")) || (deathSpace.getParent() == bDead && toPromote.getColor().equals("black"))) {
                    chessMatch.promotePawn(promotionPosition, toPromote.getColor(), (Character) deathSpace.getClientProperty("promotion"));
                    promotion = false;

                    // set the sprite in the death panel to the pawn
                    ImageIcon promoted = new ImageIcon(getClass().getResource("/" + toPromote.getSprite()));
                    Image promoteResize = promoted.getImage();
                    promoteResize = promoteResize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                    Icon resizedPromote = new ImageIcon(promoteResize);
                    deathSpace.setIcon(resizedPromote);

                    // refresh the board to reflect the promotion
                    boardRefresh();
                    toPromote = null;
                    promotionPosition = null;

                    promoteMsg.setText("");
                }

            }
        });

        // add the dead piece to its specific death panel
        if (piece.getColor().equals("white")) {
            wDead.add(deathSpace);
            wDead.revalidate();
            wDead.repaint();
        } else {
            bDead.add(deathSpace);
            bDead.revalidate();
            bDead.repaint();
        }
    }

    // if a promotion needs to happen flag all necessary fields, used primarily for the call stack to return to the regular buttons
    public void checkPromotion(ChessPiece piece, Position pos) {
        promotion = true;
        toPromote = piece;
        promotionPosition = pos;
        promoteMsg.setText("Please select a captured " + piece.getColor() + " piece for promotion.");
    }

    public void addPieceToBoard(ChessPiece pieceType) {

        ImageIcon icon;
        JButton space = null;
        Image resize = null;

        // if a piece has a type then make the button show that type of piece, otherwise let it be a blank space
        if (pieceType != null) {
            icon = new ImageIcon(getClass().getResource("/" + pieceType.getSprite()));
            resize = icon.getImage();
            resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            space = new JButton(new ImageIcon(resize));
            space.putClientProperty("type", pieceType);
        } else {
            icon = new ImageIcon(getClass().getResource("/whitespace.png"));
            resize = icon.getImage();
            resize = resize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            space = new JButton(new ImageIcon(resize));
            space.putClientProperty("type", null);
        }

        // set row and col for the button to retrieve it later on
        int spaceCount = board.getComponentCount();
        space.putClientProperty("row", spaceCount / 8);
        space.putClientProperty("col", spaceCount % 8);
        icon = new ImageIcon(resize);
        space.setIcon(icon);

        JButton finalSpace = space;

        // action sequence for every space on the board
        space.addActionListener(e -> {
            {
                // let the pieces move only if there is no promotion going on and the game isn't over
                if (!promotion && !gameComplete) {
                    ChessPiece spaceType = (ChessPiece) finalSpace.getClientProperty("type");

                    // if there is no current selected piece and the selected button has a piece that is the same color as the user, select it
                    if (selected == null) {
                        if (spaceType != null && isUserColor(spaceType)) {
                            selected = finalSpace;
                            currentPiece.setText("Current: " + selected.getClientProperty("type").toString());
                            selected.setBackground(Color.CYAN);

                            // highlight possible moves to be made with that piece
                            highlightMoves(spaceType);
                        }
                    }

                    // if there is a piece where the user is selecting
                    if (spaceType != null) {
                        // if the piece is the color belonging to the user, select that piece instead
                        if (isUserColor(spaceType)) {
                            selected.setBackground(null);
                            selected = finalSpace;
                            currentPiece.setText("Current: " + selected.getClientProperty("type").toString());
                            selected.setBackground(Color.CYAN);

                            // refresh the board to clear the possible move highlights and highlight moves for the new selection
                            boardRefresh();
                            highlightMoves(spaceType);
                        } else {
                            // if the user clicks on a piece that is not the same color as the player
                            if (selected != null) {

                                // if there is currently a selected piece, fill out the following properties for it
                                ChessPiece originalPiece = (ChessPiece) selected.getClientProperty("type");
                                Position originalPos = originalPiece.getPosition();

                                JButton targetSpace = (JButton) board.getComponent((int) finalSpace.getClientProperty("row") * 8 + (int) finalSpace.getClientProperty("col"));
                                ChessPiece target = (ChessPiece) targetSpace.getClientProperty("type");

                                // if an attack can be made for the current piece, make it
                                if (chessMatch.makeMove(currentTurn, new ChessMove(originalPos, target.getPosition()))) {

                                    // refresh the board to remove the new captured piece
                                    boardRefresh();

                                    // add the captured piece to it's death panel and switch turns
                                    ImageIcon deathIcon = new ImageIcon(getClass().getResource("/" + target.getSprite()));
                                    Image deathResize = deathIcon.getImage();
                                    deathResize = deathResize.getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                                    JButton deathSpace = new JButton(new ImageIcon(deathResize));
                                    deathSpace.putClientProperty("type", pieceType);
                                    deathIcon = new ImageIcon(deathResize);
                                    deathSpace.setIcon(deathIcon);
                                    addToDeaths(target, deathSpace);
                                    turn.setText(playerNames.get(chessMatch.getCurrentPlayer()) + "'s Turn");

                                    // if the newly captured piece was a king, end the game and display winner
                                    if (target instanceof King) {
                                        if (target.getColor().equals("white")) {
                                            chessMatch.setWinner(players.get(0));

                                        } else {
                                            chessMatch.setWinner(players.get(1));
                                        }
                                        gameComplete = true;
                                        JFrame won = new JFrame();
                                        won.setLayout(null);
                                        won.setSize(200,200);
                                        won.setTitle("Return to Menu");
                                        JLabel winner = new JLabel("Game Over!");
                                        winner.setBounds(60, 20, 100, 50);
                                        won.setLocationRelativeTo(null);
                                        won.add(winner);
                                        JButton returnMenu = new JButton("Return to Menu");
                                        returnMenu.setBounds(20, 55, 150, 30);
                                        won.add(returnMenu);
                                        returnMenu.addActionListener(event -> {
                                            JFrame menu = new MainMenu(auth, db, currentUser);
                                            this.dispose();
                                            won.dispose();
                                            chessMatch.endGame();
                                        });


                                        won.setVisible(true);
                                    }

                                    // if the captured piece was a pawn and a promotion is available, promote the pawn
                                    if (originalPiece instanceof Pawn && promotionAvailable(originalPiece.getColor())) {
                                        if ((int) finalSpace.getClientProperty("row") == 0 || (int) finalSpace.getClientProperty("row") == 7) {
                                            checkPromotion(originalPiece, new Position((int) finalSpace.getClientProperty("row"), (int) finalSpace.getClientProperty("col")));
                                        }
                                    }

                                    // refresh the board to reflect new changes and switch turn
                                    boardRefresh();
                                    turn.setText(playerNames.get(chessMatch.getCurrentPlayer()) + "'s Turn");

                                }

                                // after every movement or target capture action, deselect the piece
                                selected.setBackground(null);
                                selected = null;
                            }


                        }


                    } else {

                        // if the selects a space that has no piece on it

                        // if there is currently a piece selected, make that piece move to the newly selected space
                        if (selected != null) {
                            ChessPiece originalPiece = (ChessPiece) selected.getClientProperty("type");
                            Position originalPos = originalPiece.getPosition();

                            if (chessMatch.makeMove(currentTurn, new ChessMove(originalPos, new Position((int) finalSpace.getClientProperty("row"), (int) finalSpace.getClientProperty("col"))))) {

                                // if the piece was a pawn and a promotion is available, promote it
                                if (originalPiece instanceof Pawn && promotionAvailable(originalPiece.getColor())) {
                                    if ((int) finalSpace.getClientProperty("row") == 0 || (int) finalSpace.getClientProperty("row") == 7) {
                                        checkPromotion(originalPiece, new Position((int) finalSpace.getClientProperty("row"), (int) finalSpace.getClientProperty("col")));
                                    }
                                }
                                // refresh the board to reflect new changes and switch turn
                                boardRefresh();
                                turn.setText(playerNames.get(chessMatch.getCurrentPlayer()) + "'s Turn");
                            }

                            // after every movement or target capture action, deselect the piece
                            selected.setBackground(null);
                            selected = null;
                        }
                    }
                }
            }
        });

        // after setting all the things the piece/button can do, add it to the board
        board.add(space);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}