package gamelogic.chess;

import gamelogic.GameStatus;
import gamelogic.Player;

import java.util.List;

public class ChessTest {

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

        Player white = new Player();
        Player black = new Player();

        ChessGame game = new ChessGame(null, List.of(white, black));
        game.initializeGame();

        ChessPiece[][] board = game.getPieceBoard();

        // --- 1. Initial board sanity checks ---
        check("white king at (7,4)",
                board[7][4] instanceof King &&
                        "white".equalsIgnoreCase(board[7][4].getColor()));

        check("black king at (0,4)",
                board[0][4] instanceof King &&
                        "black".equalsIgnoreCase(board[0][4].getColor()));

        check("white pawn at (6,0)",
                board[6][0] instanceof Pawn &&
                        "white".equalsIgnoreCase(board[6][0].getColor()));

        check("black pawn at (1,7)",
                board[1][7] instanceof Pawn &&
                        "black".equalsIgnoreCase(board[1][7].getColor()));

        check("game status IN_PROGRESS after initialize",
                game.getGameStatus() == GameStatus.IN_PROGRESS);

        // --- 2. Legal pawn move (white pawn 2 steps forward) ---
        ChessMove pawnDoubleStep = new ChessMove(
                new Position(6, 4),   // from row 6, col 4
                new Position(4, 4)    // to row 4, col 4
        );

        boolean ok1 = game.makeMove(game.getCurrentPlayer(), pawnDoubleStep);
        check("white pawn double-step is legal", ok1);
        board = game.getPieceBoard(); // refresh reference

        check("pawn actually moved to (4,4)",
                board[4][4] instanceof Pawn &&
                        "white".equalsIgnoreCase(board[4][4].getColor()) &&
                        board[6][4] == null);

        // --- 3. Turn switched to black ---
        check("current player is now black",
                game.getCurrentPlayer() == black);

        // --- 4. Illegal pawn move (sideways) ---
        ChessMove illegalPawnMove = new ChessMove(
                new Position(6, 3),   // starting pawn
                new Position(6, 7)    // sideways = illegal
        );

        boolean ok2 = game.makeMove(game.getCurrentPlayer(), illegalPawnMove);
        check("illegal pawn move is rejected", !ok2);

        // --- 5. Rook move test for black rook ---
        // move black rook from (0,0) downwards if path is clear
        ChessMove rookMove = new ChessMove(
                new Position(0, 0),
                new Position(2, 0)
        );

        boolean ok3 = game.makeMove(game.getCurrentPlayer(), rookMove);
        check("black rook vertical move is legal", ok3);

        board = game.getPieceBoard();
        check("rook actually moved to (2,0)",
                board[2][0] instanceof Rook &&
                        "black".equalsIgnoreCase(board[2][0].getColor()) &&
                        board[0][0] == null);

        // --- Summary ---
        System.out.println();
        System.out.println("=== RESULT: " + passed + " / " + tests + " tests passed ===");
    }
}
