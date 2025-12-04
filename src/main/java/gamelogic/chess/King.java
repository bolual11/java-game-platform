package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class King extends ChessPiece {

    private boolean inCheck;

    public King(String color, Position position) {
        super(color, position);
        this.inCheck = false;
    }

    public boolean isInCheck() {
        return inCheck;
    }

    public void updateCheckState(boolean inCheck) {
        this.inCheck = inCheck;
    }

    // King moves only 1 square in any direction
    @Override
    public List<Position> moves(Position pos, ChessPiece[][] board) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        int[] dRow = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dCol = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < 8; i++) {
            int newR = row + dRow[i];
            int newC = col + dCol[i];

            if (newR >= 0 && newR < 8 && newC >= 0 && newC < 8) {
                validMoves.add(new Position(newR, newC));
            }
        }

        return validMoves;
    }

    @Override
    public String getSprite() {
        if(this.color.equalsIgnoreCase("white")) {
            return "king_w.png";
        }

        return "king_b.png";
    }

    @Override
    public String getDeathSprite() {
        if (this.color.equalsIgnoreCase("white")) {
            return "d_king_w.png";
        }

        return "d_king_b.png";
    }

    @Override
    public String toString() {
        return "King";
    }
}
