package gamelogic.GoGame;

import gamelogic.*;
import matchmaking.GameType;
import matchmaking.Match;
import java.util.List;

public class GoGame extends Game {

    private final int size;
    private final List<Player> goPlayers;   // ← store your own player list
    private int currentPlayerIndex;
    private boolean lastMoveWasPass;
    private Player winner;

    public GoGame(Match matchInstance, GameType gameType, List<Player> players, int size) {
        super(matchInstance, gameType, players, size, size);
        this.size = size;
        this.goPlayers = players;  // ← keep reference
        this.currentPlayerIndex = 0;
        this.lastMoveWasPass = false;
        this.winner = null;
    }

    @Override
    public void initializeGame() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                board[r][c] = 0;
            }
        }
        gameStatus = GameStatus.IN_PROGRESS;
    }

    @Override
    public void endGame() {
        gameStatus = GameStatus.FINISHED;
    }

    @Override
    public boolean validateMove(Move move) {
        if (!(move instanceof GoMove)) return false;
        GoMove gm = (GoMove) move;

        if (gm.isPass()) return true;

        int r = gm.getRow();
        int c = gm.getCol();

        return r >= 0 && r < size &&
                c >= 0 && c < size &&
                board[r][c] == 0;
    }

    @Override
    public boolean makeMove(Player player, Move move) {
        if (gameStatus != GameStatus.IN_PROGRESS) return false;
        if (player != getCurrentPlayer()) return false;

        if (!(move instanceof GoMove)) return false;
        GoMove gm = (GoMove) move;

        // PASS MOVE
        if (gm.isPass()) {
            if (lastMoveWasPass) {
                endGame();
            }
            lastMoveWasPass = true;
            switchTurns();
            return true;
        }

        lastMoveWasPass = false;

        int r = gm.getRow();
        int c = gm.getCol();

        if (!validateMove(gm)) return false;

        int color = currentPlayerIndex + 1;
        board[r][c] = color;

        removeCapturedStones(r, c, getOpponentColor());

        // Suicide rule: must have liberty after placing
        if (!hasLiberty(r, c, color, new boolean[size][size])) {
            board[r][c] = 0;
            return false;
        }

        switchTurns();
        return true;
    }

    private int getOpponentColor() {
        return (currentPlayerIndex == 0) ? 2 : 1;
    }

    @Override
    public void switchTurns() {
        currentPlayerIndex = (currentPlayerIndex + 1) % goPlayers.size();
    }

    @Override
    public boolean checkIfWon() {
        return gameStatus == GameStatus.FINISHED;
    }

    @Override
    public boolean checkIfDraw() {
        return false;
    }

    @Override
    public Player getCurrentPlayer() {
        return goPlayers.get(currentPlayerIndex);
    }

    @Override
    public Player getWinner() {
        return winner;
    }

    private boolean isValid(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    private boolean hasLiberty(int r, int c, int color, boolean[][] visited) {
        if (!isValid(r, c)) return false;
        if (visited[r][c]) return false;

        visited[r][c] = true;

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (isValid(nr, nc)) {
                if (board[nr][nc] == 0) return true;
                if (board[nr][nc] == color && hasLiberty(nr, nc, color, visited))
                    return true;
            }
        }

        return false;
    }

    private void removeCapturedStones(int r, int c, int enemyColor) {
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (isValid(nr, nc) && board[nr][nc] == enemyColor) {
                boolean[][] visited = new boolean[size][size];
                if (!hasLiberty(nr, nc, enemyColor, visited)) {
                    removeGroup(nr, nc, enemyColor);
                }
            }
        }
    }

    private void removeGroup(int r, int c, int color) {
        if (!isValid(r, c)) return;
        if (board[r][c] != color) return;

        board[r][c] = 0;

        removeGroup(r + 1, c, color);
        removeGroup(r - 1, c, color);
        removeGroup(r, c + 1, color);
        removeGroup(r, c - 1, color);
    }
}
