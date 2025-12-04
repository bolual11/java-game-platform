package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Queen extends ChessPiece {

    public Queen(String color, Position position) {
        super(color, position);
    }

    @Override
    public List<Position> moves(Position pos, ChessPiece[][] board) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // Rook-like: vertical + horizontal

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

        // Bishop-like: diagonals

        // Up-right
        for (int r = row - 1, c = col + 1; r >= 0 && c < 8; r--, c++) {
            if (!addSquareOrStop(validMoves, board, r, c)) break;
        }

        // Up-left
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (!addSquareOrStop(validMoves, board, r, c)) break;
        }

        // Down-right
        for (int r = row + 1, c = col + 1; r < 8 && c < 8; r++, c++) {
            if (!addSquareOrStop(validMoves, board, r, c)) break;
        }

        // Down-left
        for (int r = row + 1, c = col - 1; r < 8 && c >= 0; r++, c--) {
            if (!addSquareOrStop(validMoves, board, r, c)) break;
        }

        return validMoves;
    }

    private boolean addSquareOrStop(List<Position> moves,
                                    ChessPiece[][] board,
                                    int r, int c) {
        ChessPiece target = board[r][c];

        if (target == null) {
            moves.add(new Position(r, c));
            return true;
        }

        if (!target.getColor().equalsIgnoreCase(this.getColor())) {
            moves.add(new Position(r, c));
        }

        return false;
    }

    @Override
    public String getSprite() {
        if(this.color.equalsIgnoreCase("white")) {
            return "queen_w.png";
        }

        return "queen_b.png";
    }

    @Override
    public String getDeathSprite() {
        if (this.color.equalsIgnoreCase("white")) {
            return "d_queen_w.png";
        }

        return "d_queen_b.png";
    }

    @Override
    public String toString() {
        return "Queen";
    }

}
