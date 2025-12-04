package gamelogic.tictactoe;

import gamelogic.Move;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class TicTacToeMove extends Move {
    private int toRow;
    private int toCol;
    private char symbol;

    public TicTacToeMove(int toRow, int toCol, char symbol) {
        super(); // calls Move() so every move gets a timestamp
        this.toRow = toRow;
        this.toCol = toCol;
        this.symbol = symbol;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToCol() {
        return toCol;
    }

    public char getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return "Move: (" + toRow + ", " + toCol + "), Symbol: " + symbol;
    }
}
