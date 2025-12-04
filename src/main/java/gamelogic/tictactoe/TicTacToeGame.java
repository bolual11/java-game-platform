package gamelogic.tictactoe;

import gamelogic.Game;
import gamelogic.GameStatus;
import gamelogic.Move;
import gamelogic.Player;
import matchmaking.GameType;
import matchmaking.Match;


import java.util.ArrayList;
import java.util.List;

public class TicTacToeGame extends Game {
    private final int size = 3;
    private char[][] board;

    private List<int[]> winningLine = new ArrayList<>();
    private int currentPlayerIndex = 0;
    private Player winner = null;

    public TicTacToeGame(Match match, GameType type, List<Player> players) {
        super(match, GameType.TICTACTOE, players, 3, 3);
    }

    @Override
    public void initializeGame(){
        for (int i = 0; i < size; i++){
            for (int j = 0; j < size; j++){
                board[i][j] = ' ';
            }
        }
        winningLine.clear();
        currentPlayerIndex = 0;
        winner = null;
        setGameStatus(GameStatus.IN_PROGRESS);
    }

    @Override
    public void endGame(){
        setGameStatus(GameStatus.FINISHED);
    }

    @Override
    public boolean validateMove(Move move){
        if (!(move instanceof TicTacToeMove)){
            return false;
        }

        TicTacToeMove t_move = (TicTacToeMove) move;
        int row = t_move.getToRow();
        int col = t_move.getToCol();

        // check if the move's coordinates are within the bounds of the board
        if (row < 0 || row >= size || col < 0 || col >= size){
            return false;
        }

        // ensure that the cell is empty
        return board[row][col] == 0;
    }

    public boolean makeMove(Player player, Move move){
        if (!validateMove(move)){
            return false;
        }

        TicTacToeMove t_move = (TicTacToeMove) move;
        int row = t_move.getToRow();
        int col = t_move.getToCol();
        char symbol = t_move.getSymbol();

        // place the current player's symbol on the board
        board[row][col] = symbol;

        // check if this was a winning move
        if (checkIfWon()) {
            winner = player;
            endGame();
            return true;
        }

        // check if the game ended in a draw
        if (checkIfDraw()) {
            endGame();
            return true;
        }

        switchTurns();
        return true;
    }

    @Override
    public boolean checkIfWon(){
        winningLine.clear();

        // check all the rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                winningLine.add(new int[] {i, 0});
                winningLine.add(new int[] {i, 1});
                winningLine.add(new int[] {i, 2});
                return true;
            }
        }

        // check all the columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                winningLine.add(new int[] {0, j});
                winningLine.add(new int[] {1, j});
                winningLine.add(new int[] {2, j});
                return true;
            }
        }

        // check the main diagonal
        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            winningLine.add(new int[] {0, 0});
            winningLine.add(new int[] {1, 1});
            winningLine.add(new int[] {2, 2});
            return true;
        }

        // check the anti-diagonal
        if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            winningLine.add(new int[] {0, 2});
            winningLine.add(new int[] {1, 1});
            winningLine.add(new int[] {2, 0});
            return true;
        }
        return false;
    }

    @Override
    public boolean checkIfDraw(){
        // if there is no winner and the board is full, it is a draw
        if (winner != null){
            return false;
        }

        for (int i = 0; i < size; i++){
            for (int j = 0; j < size; j++){
                if (board[i][j] == 0){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void switchTurns() {
        // currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    @Override
    public Player getCurrentPlayer() {
        // return players.get(currentPlayerIndex);
        return null;
    }

    @Override
    public Player getWinner() {
        return winner;
    }

    public List<int[]> getWinningLine() {
        return winningLine;
    }

}
