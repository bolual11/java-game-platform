package gamelogic;

import matchmaking.GameType;
import matchmaking.Match;

import java.util.List;

// TODO: import the classes Match, GameType, and Player

public abstract class Game {
    private final List<Player> players;
    protected Match matchInstance;
    protected GameType gameType;
    protected int[][] board;
    //protected List<Player> players;
    protected GameStatus gameStatus;

    public Game(Match matchInstance, GameType gameType, List<Player> players, int boardRows, int boardCols) {
        this.matchInstance = matchInstance;
        this.gameType = gameType;
        this.players = players;
        this.board = new int[boardRows][boardCols];
        this.gameStatus = GameStatus.WAITING;
    }

    public abstract void initializeGame();

    public abstract void endGame();

    public abstract boolean validateMove(Move move);

    public abstract boolean checkIfWon();

    public abstract boolean checkIfDraw();

    public abstract boolean makeMove(Player player, Move move);

    public abstract void switchTurns();


    public void setGameStatus(GameStatus status) {
        this.gameStatus = status;
    }
    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public abstract Player getCurrentPlayer();

    public abstract Player getWinner();

    public int[][] getBoardState() {
        return board;
    }
}
