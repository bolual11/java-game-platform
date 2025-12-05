package gamelogic.go;

import gamelogic.GameStatus;
import gamelogic.Player;
import gamelogic.GoGame.GoGame;
import gamelogic.GoGame.GoMove;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GoGameTest {

    private Player black;
    private Player white;
    private GoGame game;

    @BeforeEach
    void setUp() {
        black = new Player();
        white = new Player();

        // Match + GameType can be null because GoGame does not use them
        game = new GoGame(null, null, List.of(black, white), 9);
        game.initializeGame();
    }

    @Test
    void testGameStartsInProgress() {
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus(),
                "Game should start in IN_PROGRESS state");
    }

    @Test
    void testBlackPlacement() {
        GoMove move = new GoMove(4, 4);
        assertTrue(game.makeMove(black, move), "Black should be able to play at (4,4)");

        int[][] board = game.getBoardState();
        assertEquals(1, board[4][4], "Board should record a black stone at (4,4)");
    }

    @Test
    void testTurnSwitchesToWhite() {
        game.makeMove(black, new GoMove(4, 4));
        assertEquals(white, game.getCurrentPlayer(), "Turn should switch to White");
    }

    @Test
    void testWhitePlacement() {
        game.makeMove(black, new GoMove(4, 4));

        GoMove m2 = new GoMove(4, 5);
        assertTrue(game.makeMove(white, m2), "White should be able to play at (4,5)");

        int[][] board = game.getBoardState();
        assertEquals(2, board[4][5], "Board should record a white stone at (4,5)");
    }

    @Test
    void testIllegalMoveOnOccupied() {
        game.makeMove(black, new GoMove(4, 4));

        // White tries to play on the same spot
        assertFalse(game.makeMove(white, new GoMove(4, 4)),
                "Move should be illegal because (4,4) is occupied");
    }

    @Test
    void testPassMovesEndGame() {
        // Black passes
        assertTrue(game.makeMove(black, new GoMove(true)),
                "Black pass should be accepted");

        // White passes → game ends
        assertTrue(game.makeMove(white, new GoMove(true)),
                "White pass should be accepted");

        assertEquals(GameStatus.FINISHED, game.getGameStatus(),
                "Game should end after two consecutive passes");
    }
}
