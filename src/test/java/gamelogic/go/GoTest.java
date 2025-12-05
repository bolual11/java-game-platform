package gamelogic.go;

import gamelogic.*;
import gamelogic.GoGame.GoGame;
import gamelogic.GoGame.GoMove;

import java.util.List;

public class GoTest {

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

        Player black = new Player();
        Player white = new Player();

        // We pass null for Match and GameType since GoGame does not use them
        GoGame game = new GoGame(null, null, List.of(black, white), 9);
        game.initializeGame();

        int[][] board = game.getBoardState();

        // 1. Game should be IN_PROGRESS after starting
        check("game status IN_PROGRESS", game.getGameStatus() == GameStatus.IN_PROGRESS);

        // 2. Black places at (4,4)
        GoMove m1 = new GoMove(4, 4);
        boolean ok1 = game.makeMove(black, m1);
        check("black can place at (4,4)", ok1);
        check("board[4][4] == 1 (black)", board[4][4] == 1);

        // 3. Turn should switch to white
        check("current player is now white", game.getCurrentPlayer() == white);

        // 4. White places at (4,5)
        GoMove m2 = new GoMove(4, 5);
        boolean ok2 = game.makeMove(white, m2);
        check("white can place at (4,5)", ok2);
        check("board[4][5] == 2 (white)", board[4][5] == 2);

        // 5. Illegal move: black tries to play on (4,4) which is occupied
        GoMove illegal = new GoMove(4, 4);
        boolean ok3 = game.makeMove(black, illegal);
        check("illegal move rejected (occupied)", !ok3);

        // 6. Black passes
        boolean ok4 = game.makeMove(black, new GoMove(true));
        check("black pass accepted", ok4);

        // 7. White passes → game ends
        boolean ok5 = game.makeMove(white, new GoMove(true));
        check("white pass accepted", ok5);

        check("game status FINISHED after two passes",
                game.getGameStatus() == GameStatus.FINISHED);

        // Summary
        System.out.println("\n=== RESULT: " + passed + " / " + tests + " tests passed ===");
    }
}
