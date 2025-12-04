package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Rook extends ChessPiece {

    public Rook(String color, Position position) {
        super(color, position);
    }

    // Moves horizontally or vertically any number of squares
    @Override
    public List<Position> moves(Position pos, ChessPiece[][] board) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // Up
        for (int r = row - 1; r >= 0; r--) {
            if (!addSquareOrStop(validMoves, board, r, col)) break;
        }

        // Down
        for (int r = row + 1; r < 8; r++) {
            if (!addSquareOrStop(validMoves, board, r, col)) break;
        }

        // Left
        for (int c = col - 1; c >= 0; c--) {
            if (!addSquareOrStop(validMoves, board, row, c)) break;
        }

        // Right
        for (int c = col + 1; c < 8; c++) {
            if (!addSquareOrStop(validMoves, board, row, c)) break;
        }

        return validMoves;
    }

    /**
     * If square (r,c) is:
     *  - empty: add it and keep going
     *  - enemy piece: add it and stop
     *  - own piece: stop, don't add
     */
    private boolean addSquareOrStop(List<Position> moves,
                                    ChessPiece[][] board,
                                    int r, int c) {
        ChessPiece target = board[r][c];

        if (target == null) {
            moves.add(new Position(r, c));
            return true; // keep going
        }

        if (!target.getColor().equalsIgnoreCase(this.getColor())) {
            moves.add(new Position(r, c)); // capture
        }

        return false; // stop either way
    }

}
