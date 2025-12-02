package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Rook extends ChessPiece {

    public Rook(String color, Position position) {
        super(color, position);
    }

    // Moves horizontally or vertically any number of squares
    @Override
    public List<Position> moves(Position pos) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // Move up
        for (int r = row + 1; r < 8; r++) {
            validMoves.add(new Position(r, col));
        }

        // Move down
        for (int r = row - 1; r >= 0; r--) {
            validMoves.add(new Position(r, col));
        }

        // Move right
        for (int c = col + 1; c < 8; c++) {
            validMoves.add(new Position(row, c));
        }

        // Move left
        for (int c = col - 1; c >= 0; c--) {
            validMoves.add(new Position(row, c));
        }

        return validMoves;
    }
}
