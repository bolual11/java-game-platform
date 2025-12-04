package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends ChessPiece {

    public Pawn(String color, Position position) {
        super(color, position);
    }

    @Override
    public List<Position> moves(Position pos, ChessPiece[][] board) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // White moves "up" (towards row 0), black moves "down" (towards row 7)
        int dir = getColor().equalsIgnoreCase("white") ? -1 : 1;

        // One step forward
        int nextRow = row + dir;
        if (nextRow >= 0 && nextRow < 8 && board[nextRow][col] == null) {
            validMoves.add(new Position(nextRow, col));

            // Two steps from starting row (only if both squares are empty)
            int startRow = getColor().equalsIgnoreCase("white") ? 6 : 1;
            int twoStepRow = row + 2 * dir;
            if (row == startRow &&
                    twoStepRow >= 0 && twoStepRow < 8 &&
                    board[twoStepRow][col] == null) {
                validMoves.add(new Position(twoStepRow, col));
            }
        }

        // Diagonal captures
        int captureRow = row + dir;
        if (captureRow >= 0 && captureRow < 8) {
            // left diagonal
            if (col - 1 >= 0) {
                ChessPiece left = board[captureRow][col - 1];
                if (left != null && !left.getColor().equalsIgnoreCase(getColor())) {
                    validMoves.add(new Position(captureRow, col - 1));
                }
            }
            // right diagonal
            if (col + 1 < 8) {
                ChessPiece right = board[captureRow][col + 1];
                if (right != null && !right.getColor().equalsIgnoreCase(getColor())) {
                    validMoves.add(new Position(captureRow, col + 1));
                }
            }
        }

        return validMoves;
    }

    @Override
    public String getSprite() {
        if(this.color.equalsIgnoreCase("white")) {
            return "pawn_w.png";
        }

        return "pawn_b.png";
    }

    @Override
    public String getDeathSprite() {
        if (this.color.equalsIgnoreCase("white")) {
            return "d_pawn_w.png";
        }

        return "d_pawn_b.png";
    }

    @Override
    public String toString() {
        return "Pawn";
    }

}

