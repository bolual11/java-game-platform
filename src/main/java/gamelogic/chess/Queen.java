package gamelogic.chess;

import java.util.ArrayList;
import java.util.List;

public class Queen extends ChessPiece {

    public Queen(String color, Position position) {
        super(color, position);
    }

    @Override
    public List<Position> moves(Position pos) {
        List<Position> validMoves = new ArrayList<>();

        int row = pos.getRow();
        int col = pos.getColumn();

        // Rook-like (vertical & horizontal)
        for (int r = row + 1; r < 8; r++) validMoves.add(new Position(r, col));
        for (int r = row - 1; r >= 0; r--) validMoves.add(new Position(r, col));
        for (int c = col + 1; c < 8; c++) validMoves.add(new Position(row, c));
        for (int c = col - 1; c >= 0; c--) validMoves.add(new Position(row, c));

        // Bishop-like (diagonal)
        for (int r = row + 1, c = col + 1; r < 8 && c < 8; r++, c++) validMoves.add(new Position(r, c));
        for (int r = row + 1, c = col - 1; r < 8 && c >= 0; r++, c--) validMoves.add(new Position(r, c));
        for (int r = row - 1, c = col + 1; r >= 0 && c < 8; r--, c++) validMoves.add(new Position(r, c));
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) validMoves.add(new Position(r, c));

        return validMoves;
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
