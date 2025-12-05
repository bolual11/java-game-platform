package gamelogic.GoGame;

import gamelogic.Move;

public class GoMove extends Move {
    private final int row;
    private final int col;
    private final boolean pass;

    public GoMove(int row, int col) {
        super();
        this.row = row;
        this.col = col;
        this.pass = false;
    }

    public GoMove(boolean pass) {
        super();
        this.row = -1;
        this.col = -1;
        this.pass = pass;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isPass() { return pass; }

    @Override
    public String toString() {
        return pass ? "PASS" : "(" + row + ", " + col + ")";
    }
}

