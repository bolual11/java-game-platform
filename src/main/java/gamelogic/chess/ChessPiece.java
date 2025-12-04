package gamelogic.chess;

public abstract class ChessPiece {

    protected String color;         // "white" or "black"
    protected Position position;
    protected boolean isCaptured;

    public ChessPiece(String color, Position position) {
        this.color = color;
        this.position = position;
        this.isCaptured = false;
    }

    public String getColor() {
        return color;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position pos) {
        this.position = pos;
    }

    public boolean isCaptured() {
        return isCaptured;
    }

    public void capture() {
        this.isCaptured = true;
    }

    // UML: moves(pos: Position): List<Position>
    public abstract java.util.List<Position> moves(Position pos, ChessPiece[][] board);

    public abstract String getSprite();

    public abstract String getDeathSprite();

    public abstract String toString();
}
