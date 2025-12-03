package gamelogic.chess;

import gamelogic.Move;
import java.util.Date;

public class ChessMove extends Move {

    private final Position from;
    private final Position to;
    private final Character promotion;  // 'Q', 'R', 'B', 'N' or null

    public ChessMove(Position from, Position to) {
        super();
        this.from = from;
        this.to = to;
        this.promotion = null;
    }

    public ChessMove(Position from, Position to, Character promotion) {
        super();
        this.from = from;
        this.to = to;
        this.promotion = promotion;
    }

    public ChessMove(Position from, Position to, Character promotion, Date timestamp) {
        super(timestamp);
        this.from = from;
        this.to = to;
        this.promotion = promotion;
    }

    public Position getFrom() {
        return from;
    }

    public Position getTo() {
        return to;
    }

    public Character getPromotion() {
        return promotion;
    }

    @Override
    public String toString() {
        return "ChessMove{" +
                "from=(" + from.getRow() + "," + from.getColumn() + ")" +
                ", to=(" + to.getRow() + "," + to.getColumn() + ")" +
                (promotion != null ? ", promotion=" + promotion : "") +
                ", timestamp=" + timestamp +
                '}';
    }
}
