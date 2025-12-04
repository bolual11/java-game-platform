package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends ChessPiece {

    public Pawn(String color, Position position) {
        super(color, position);
    }

    @Override
    public List<Position> moves(Position pos) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // Direction: white moves up (-1), black moves down (+1)
        int dir = color.equals("white") ? -1 : 1;

        // 1-step forward
        int forwardRow = row + dir;
        if (forwardRow >= 0 && forwardRow < 8) {
            validMoves.add(new Position(forwardRow, col));
        }

        // 2-step forward (starting rows: white = 6, black = 1)
        boolean isStartRow = (color.equals("white") && row == 6) ||
                (color.equals("black") && row == 1);

        if (isStartRow) {
            int twoForward = row + (2 * dir);
            if (twoForward >= 0 && twoForward < 8) {
                validMoves.add(new Position(twoForward, col));
            }
        }

        // Diagonal captures (left & right)
        int diagLeft = col - 1;
        int diagRight = col + 1;

        if (diagLeft >= 0) validMoves.add(new Position(forwardRow, diagLeft));
        if (diagRight < 8) validMoves.add(new Position(forwardRow, diagRight));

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

