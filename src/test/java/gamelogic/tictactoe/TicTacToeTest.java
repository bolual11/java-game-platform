package gamelogic.tictactoe;

import gamelogic.GameStatus;
import gamelogic.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeTest {

    private Player p1;
    private Player p2;
    private TicTacToeGame game;

    @BeforeEach
    void setUp() {
        p1 = new Player();
        p2 = new Player();
        game = new TicTacToeGame(null, List.of(p1, p2));
        game.initializeGame();
    }

    @Test
    void gameStartsInProgress() {
        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus(),
                "Game should be IN_PROGRESS after initializeGame()");
    }

    @Test
    void currentPlayerIsP1AfterInitialize() {
        assertSame(p1, game.getCurrentPlayer(),
                "Current player should be p1 after initializeGame()");
    }

    @Test
    void emptyCellIsValidMove() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        assertTrue(game.validateMove(firstPlacement),
                "Empty cell (0,0) should be a valid move");
    }

    @Test
    void outOfBoundsCellIsInvalidMove() {
        TicTacToeMove outOfBoundsPlacement = new TicTacToeMove(-1, 0, 'X');
        assertFalse(game.validateMove(outOfBoundsPlacement),
                "Out-of-bounds cell should not be a valid move");
    }

    @Test
    void placingSymbolOnEmptyCellWorks() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        assertTrue(game.makeMove(p1, firstPlacement),
                "Placing a symbol on an empty cell should succeed");

        // After placing at (0,0), that cell should not be valid anymore
        TicTacToeMove secondPlacementSameCell = new TicTacToeMove(0, 0, 'O');
        assertFalse(game.validateMove(secondPlacementSameCell),
                "Cannot place again on an occupied cell");
    }

    @Test
    void turnSwitchesAfterValidMove() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        game.makeMove(p1, firstPlacement);

        assertSame(p2, game.getCurrentPlayer(),
                "Turn should switch to p2 after p1's move");
    }

    @Test
    void invalidMoveDoesNotChangeTurn() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        game.makeMove(p1, firstPlacement);

        Player beforeInvalid = game.getCurrentPlayer(); // should be p2
        boolean placedOnTakenCell = game.makeMove(beforeInvalid, new TicTacToeMove(0, 0, 'O'));

        assertFalse(placedOnTakenCell,
                "Placing on an occupied cell should be rejected");
        assertSame(beforeInvalid, game.getCurrentPlayer(),
                "Current player should stay the same after invalid move");
    }

    @Test
    void secondValidPlacementForP2SucceedsAndTurnReturnsToP1() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        game.makeMove(p1, firstPlacement);

        boolean secondPlacementOk = game.makeMove(p2, new TicTacToeMove(1, 1, 'O'));
        assertTrue(secondPlacementOk,
                "Second valid placement for p2 should succeed");

        assertSame(p1, game.getCurrentPlayer(),
                "Turn should switch back to p1 after p2's move");
    }

    @Test
    void winnerIsNullWhenNoWinHasOccurred() {
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        game.makeMove(p1, firstPlacement);

        TicTacToeMove secondPlacement = new TicTacToeMove(1, 1, 'O');
        game.makeMove(p2, secondPlacement);

        assertNull(game.getWinner(),
                "Winner should be null when no win has occurred");
    }

    @Test
    void initializeGameResetsState() {
        // Make a couple of moves first
        game.makeMove(p1, new TicTacToeMove(0, 0, 'X'));
        game.makeMove(p2, new TicTacToeMove(1, 1, 'O'));

        game.initializeGame();

        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus(),
                "Game status should be IN_PROGRESS after re-initialize");
        assertNull(game.getWinner(),
                "Winner should be cleared after re-initialize");
        assertSame(p1, game.getCurrentPlayer(),
                "Current player should reset to p1 after re-initialize");
        assertTrue(game.getWinningLine().isEmpty(),
                "Winning line should be empty after re-initialize");
    }
}
