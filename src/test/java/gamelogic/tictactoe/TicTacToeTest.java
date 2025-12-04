package gamelogic.tictactoe;

import gamelogic.GameStatus;
import gamelogic.Player;

import java.util.List;

public class TicTacToeTest {

    private static int tests = 0;
    private static int passed = 0;

    private static void check(String name, boolean condition) {
        tests++;
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {

        Player p1 = new Player();
        Player p2 = new Player();

        TicTacToeGame game = new TicTacToeGame(null, List.of(p1, p2));
        game.initializeGame();

        // 1. Game starts correctly
        check("game status is IN_PROGRESS after initialize",
                game.getGameStatus() == GameStatus.IN_PROGRESS);

        check("current player is p1 after initialize",
                game.getCurrentPlayer() == p1);

        // 2. validateMove: empty cell inside the board is valid
        TicTacToeMove firstPlacement = new TicTacToeMove(0, 0, 'X');
        boolean validEmptyCell = game.validateMove(firstPlacement);
        check("empty cell (0,0) is a valid move", validEmptyCell);

        // 3. validateMove: out-of-bounds placement is invalid
        TicTacToeMove outOfBoundsPlacement = new TicTacToeMove(-1, 0, 'X');
        boolean validOutOfBounds = game.validateMove(outOfBoundsPlacement);
        check("out-of-bounds cell is not a valid move", !validOutOfBounds);

        // 4. makeMove: placing a symbol on an empty cell works
        boolean placedOk = game.makeMove(p1, firstPlacement);
        check("placing symbol on empty cell succeeds", placedOk);

        // After placing at (0,0), that cell should no longer be valid
        boolean canPlaceAgainSameCell = game.validateMove(new TicTacToeMove(0, 0, 'O'));
        check("cannot place again on an occupied cell", !canPlaceAgainSameCell);

        // 5. Turn switches after a successful placement
        check("turn switches to p2 after p1's move",
                game.getCurrentPlayer() == p2);

        // 6. Invalid placement (occupied cell) should not change the turn
        Player beforeInvalid = game.getCurrentPlayer();  // should be p2
        boolean placedOnTakenCell = game.makeMove(p2, new TicTacToeMove(0, 0, 'O'));
        check("placing on occupied cell is rejected", !placedOnTakenCell);
        check("current player stays the same after invalid move",
                game.getCurrentPlayer() == beforeInvalid);

        // 7. Another valid placement for p2 on a different cell
        boolean secondPlacementOk = game.makeMove(p2, new TicTacToeMove(1, 1, 'O'));
        check("second valid placement for p2 succeeds", secondPlacementOk);

        // Now it should be p1's turn again
        check("turn switches back to p1 after p2's move",
                game.getCurrentPlayer() == p1);

        // 8. Winner should still be null (we are not testing win logic here)
        check("winner is null when no win has occurred",
                game.getWinner() == null);

        // 9. initializeGame should reset state
        game.initializeGame();
        check("game status is IN_PROGRESS after re-initialize",
                game.getGameStatus() == GameStatus.IN_PROGRESS);
        check("winner is cleared after re-initialize",
                game.getWinner() == null);
        check("current player reset to p1 after re-initialize",
                game.getCurrentPlayer() == p1);
        check("winning line is empty after re-initialize",
                game.getWinningLine().isEmpty());

        System.out.println();
        System.out.println("=== RESULT: " + passed + " / " + tests + " tests passed ===");
    }
}

