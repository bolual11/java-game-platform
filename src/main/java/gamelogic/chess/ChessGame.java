package gamelogic.chess;

import gamelogic.Game;
import gamelogic.GameStatus;
import gamelogic.Move;
import gamelogic.Player;
import matchmaking.GameType;
import matchmaking.Match;

import java.util.List;

public class ChessGame extends Game {

    private final ChessPiece[][] pieces = new ChessPiece[8][8];
    private final List<Player> players;     // local reference, since Game.players is private
    private int currentPlayerIndex = 0;     // players.get(0) = white, players.get(1) = black (by convention)
    private Player winner = null;

    public ChessGame(Match matchInstance, List<Player> players) {
        super(matchInstance, GameType.CHESS, players, 8, 8);
        this.players = players;
    }

    @Override
    public void initializeGame() {
        // Pawns
        for (int c = 0; c < 8; c++) {
            pieces[6][c] = new Pawn("white", new Position(6, c));
            pieces[1][c] = new Pawn("black", new Position(1, c));
        }

        // White back rank (row 7)
        pieces[7][0] = new Rook("white", new Position(7, 0));
        pieces[7][1] = new Knight("white", new Position(7, 1));
        pieces[7][2] = new Bishop("white", new Position(7, 2));
        pieces[7][3] = new Queen("white", new Position(7, 3));
        pieces[7][4] = new King("white", new Position(7, 4));
        pieces[7][5] = new Bishop("white", new Position(7, 5));
        pieces[7][6] = new Knight("white", new Position(7, 6));
        pieces[7][7] = new Rook("white", new Position(7, 7));

        // Black back rank (row 0)
        pieces[0][0] = new Rook("black", new Position(0, 0));
        pieces[0][1] = new Knight("black", new Position(0, 1));
        pieces[0][2] = new Bishop("black", new Position(0, 2));
        pieces[0][3] = new Queen("black", new Position(0, 3));
        pieces[0][4] = new King("black", new Position(0, 4));
        pieces[0][5] = new Bishop("black", new Position(0, 5));
        pieces[0][6] = new Knight("black", new Position(0, 6));
        pieces[0][7] = new Rook("black", new Position(0, 7));

        // Optional: if GUI uses int[][] board, you can fill it here later
        gameStatus = GameStatus.IN_PROGRESS;
    }

    @Override
    public boolean validateMove(Move move) {
        if (!(move instanceof ChessMove)) {
            return false;
        }
        ChessMove cm = (ChessMove) move;

        Position from = cm.getFrom();
        Position to = cm.getTo();

        if (!isOnBoard(from) || !isOnBoard(to)) {
            return false;
        }

        ChessPiece piece = pieces[from.getRow()][from.getColumn()];
        if (piece == null) {
            return false; // no piece to move
        }

        // Decide expected colour from current player index
        String expectedColor = (currentPlayerIndex == 0) ? "white" : "black";
        if (!piece.getColor().equalsIgnoreCase(expectedColor)) {
            return false;
        }

        // Check if the destination is one of the piece's allowed moves
        List<Position> possibleMoves = piece.moves(from, pieces);
        boolean found = false;
        for (Position p : possibleMoves) {
            if (p.getRow() == to.getRow() && p.getColumn() == to.getColumn()) {
                found = true;
                break;
            }
        }
        if (!found) {
            return false;
        }

        // Don't allow capturing your own piece
        ChessPiece target = pieces[to.getRow()][to.getColumn()];
        if (target != null && target.getColor().equalsIgnoreCase(piece.getColor())) {
            return false;
        }

        // NOTE: we are NOT doing "does this leave my king in check?" for the prototype.
        return true;
    }

    @Override
    public boolean makeMove(Player player, Move move) {
        // For now we just trust currentPlayerIndex, not the Player object
        if (!validateMove(move)) {
            return false;
        }

        ChessMove cm = (ChessMove) move;
        Position from = cm.getFrom();
        Position to = cm.getTo();

        ChessPiece piece = pieces[from.getRow()][from.getColumn()];
        ChessPiece target = pieces[to.getRow()][to.getColumn()];

        if (target != null) {
            target.capture();
            // If you capture a king, game over
            if (target instanceof King) {
                winner = getCurrentPlayer();
                gameStatus = GameStatus.FINISHED;
            }
        }

        pieces[to.getRow()][to.getColumn()] = piece;
        pieces[from.getRow()][from.getColumn()] = null;
        piece.setPosition(to);

        // Simple promotion handling (optional for now)
        if (piece instanceof Pawn) {
            if (cm.getPromotion() != null) {
                int lastRank = piece.getColor().equalsIgnoreCase("white") ? 0 : 7;
                if (to.getRow() == lastRank) {
                    promotePawn(to, piece.getColor(), cm.getPromotion());
                }
            }
        }

        switchTurns();
        return true;
    }

    public void promotePawn(Position pos, String color, char promotion) {
        int r = pos.getRow();
        int c = pos.getColumn();
        switch (Character.toUpperCase(promotion)) {
            case 'Q':
                pieces[r][c] = new Queen(color, pos);
                break;
            case 'R':
                pieces[r][c] = new Rook(color, pos);
                break;
            case 'B':
                pieces[r][c] = new Bishop(color, pos);
                break;
            case 'N':
                pieces[r][c] = new Knight(color, pos);
                break;
            default:
                // if invalid char, just leave it as a pawn
                break;
        }
    }

    @Override
    public void switchTurns() {
        currentPlayerIndex = 1 - currentPlayerIndex; // assumes exactly 2 players
    }

    @Override
    public boolean checkIfWon() {
        return winner != null && gameStatus == GameStatus.FINISHED;
    }

    @Override
    public boolean checkIfDraw() {
        // For P3 prototype it's fine to leave draw unimplemented.
        // You can always add stalemate detection later.
        return false;
    }

    @Override
    public void endGame() {
        gameStatus = GameStatus.FINISHED;
        // Optional: update Match with result if your team wires that in
    }

    @Override
    public Player getCurrentPlayer() {
        if (players == null || players.isEmpty()) {
            return null;
        }
        // assumes players.get(0) is white, players.get(1) is black
        return players.get(currentPlayerIndex);
    }

    @Override
    public Player getWinner() {
        return winner;
    }

    private boolean isOnBoard(Position p) {
        int r = p.getRow();
        int c = p.getColumn();
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }

    public void setWinner(Player newWinner) {
        winner = newWinner;
    }

    // Optional: your GUI can use this to know what's on the board
    public ChessPiece[][] getPieceBoard() {
        return pieces;
    }
}

