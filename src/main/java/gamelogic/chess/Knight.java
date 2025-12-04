package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Knight extends ChessPiece {

    // All 8 L-shaped moves
    private static final int[][] OFFSETS = {
            { 2, 1}, { 2, -1},
            {-2, 1}, {-2, -1},
            { 1, 2}, { 1, -2},
            {-1, 2}, {-1, -2}
    };

    public Knight(String color, Position position) {
        super(color, position);
    }

    @Override
    public List<Position> moves(Position pos, ChessPiece[][] board) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        for (int[] offset : OFFSETS) {
            int newRow = row + offset[0];
            int newCol = col + offset[1];

            // stay on the 8x8 board
            if (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                validMoves.add(new Position(newRow, newCol));
            }
        }

        return validMoves;
    }

    @Override
    public String getSprite() {
        if(this.color.equalsIgnoreCase("white")) {
            return "knight_w.png";
        }

        return "knight_b.png";
    }

    @Override
    public String getDeathSprite() {
        if (this.color.equalsIgnoreCase("white")) {
            return "d_knight_w.png";
        }

        return "d_knight_b.png";
    }

    @Override
    public String toString() {
        return "Knight";
    }
}

