package gamelogic.chess;

import gamelogic.GameStatus;
import gamelogic.Player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChessTest {

    private Player white;
    private Player black;
    private ChessGame game;

    @BeforeEach
    void setup() {
        white = new Player();
        black = new Player();
        game = new ChessGame(null, List.of(white, black));
        game.initializeGame();
    }

    // --------------------------------------------------------
    // Test 1: Initial board sanity checks
    // --------------------------------------------------------
    @Test
    void testInitialBoardSetup() {
        ChessPiece[][] board = game.getPieceBoard();

        assertTrue(board[7][4] instanceof King &&
                        board[7][4].getColor().equalsIgnoreCase("white"),
                "White king should be at (7,4)");

        assertTrue(board[0][4] instanceof King &&
                        board[0][4].getColor().equalsIgnoreCase("black"),
                "Black king should be at (0,4)");

        assertTrue(board[6][0] instanceof Pawn &&
                        board[6][0].getColor().equalsIgnoreCase("white"),
                "White pawn should be at (6,0)");

        assertTrue(board[1][7] instanceof Pawn &&
                        board[1][7].getColor().equalsIgnoreCase("black"),
                "Black pawn should be at (1,7)");

        assertEquals(GameStatus.IN_PROGRESS, game.getGameStatus(),
                "Game should be IN_PROGRESS after initialize()");
    }

    // --------------------------------------------------------
    // Test 2: White pawn double-step move
    // --------------------------------------------------------
    @Test
    void testWhitePawnDoubleStep() {
        ChessMove move = new ChessMove(
                new Position(6, 4),
                new Position(4, 4)
        );

        boolean ok = game.makeMove(white, move);
        assertTrue(ok, "White pawn double-step should be legal");

        ChessPiece[][] board = game.getPieceBoard();

        assertTrue(board[4][4] instanceof Pawn &&
                        board[4][4].getColor().equalsIgnoreCase("white"),
                "Pawn should now be at (4,4)");

        assertNull(board[6][4], "Original square (6,4) should now be empty");
    }

    // --------------------------------------------------------
    // Test 3: Turn switches after a legal move
    // --------------------------------------------------------
    @Test
    void testTurnSwitchesAfterMove() {
        ChessMove move = new ChessMove(
                new Position(6, 4),
                new Position(4, 4)
        );

        game.makeMove(white, move);

        assertEquals(black, game.getCurrentPlayer(),
                "After a white move, it should be black's turn");
    }

    // --------------------------------------------------------
    // Test 4: Illegal pawn sideways move is rejected
    // --------------------------------------------------------
    @Test
    void testIllegalPawnSidewaysMove() {
        // make legal white move first so it's black's turn
        game.makeMove(white, new ChessMove(new Position(6, 4), new Position(4, 4)));

        ChessMove sideways = new ChessMove(
                new Position(6, 3),
                new Position(6, 7)
        );

        boolean ok = game.makeMove(black, sideways);
        assertFalse(ok, "Sideways pawn move should be rejected");
    }

    // --------------------------------------------------------
    // Test 5: Rook cannot move through blocking pawn
    // --------------------------------------------------------
    @Test
    void testRookBlockedByPawn() {
        // White moves first so it's black's turn
        game.makeMove(white, new ChessMove(new Position(6, 4), new Position(4, 4)));

        ChessMove rookMove = new ChessMove(
                new Position(0, 0), // black rook
                new Position(2, 0)  // tries to jump over pawn at (1,0)
        );

        boolean ok = game.makeMove(black, rookMove);
        assertFalse(ok, "Rook should not be able to move through a blocking pawn");

        ChessPiece[][] board = game.getPieceBoard();

        assertNull(board[2][0], "Rook should NOT be at (2,0)");
        assertTrue(board[0][0] instanceof Rook,
                "Rook should still be at original position (0,0)");
    }

    // --------------------------------------------------------
    // Test 6: Knight movement (L-shape and jumping)
    // --------------------------------------------------------
    @Test
    void testKnightMovement() {
        ChessPiece[][] board = game.getPieceBoard();

        assertTrue(board[7][1] instanceof Knight,
                "White knight should start at (7,1)");

        // Knight jumps over pieces from (7,1) to (5,2)
        ChessMove move = new ChessMove(
                new Position(7, 1),
                new Position(5, 2)
        );

        boolean ok = game.makeMove(white, move);
        assertTrue(ok, "Knight should be able to move in an L-shape and jump over pieces");

        board = game.getPieceBoard();

        assertTrue(board[5][2] instanceof Knight,
                "Knight should now be at (5,2)");
        assertNull(board[7][1], "Original knight square (7,1) should be empty");
    }

    // --------------------------------------------------------
    // Test 7: Bishop diagonal movement (after freeing path)
    // --------------------------------------------------------
    @Test
    void testBishopDiagonalMovement() {
        // Free the path for the bishop at (7,2).
        // Move pawn at (6,1) -> (4,1)
        game.makeMove(white, new ChessMove(new Position(6, 1), new Position(4, 1)));
        game.makeMove(black, new ChessMove(new Position(1, 0), new Position(2, 0))); // black random move

        // Move pawn at (6,3) -> (4,3) so diagonals are more open
        game.makeMove(white, new ChessMove(new Position(6, 3), new Position(4, 3)));
        game.makeMove(black, new ChessMove(new Position(1, 1), new Position(2, 1))); // black random move

        // Now bishop at (7,2) can go to (5,0) diagonally
        ChessMove bishopMove = new ChessMove(
                new Position(7, 2),
                new Position(5, 0)
        );

        boolean ok = game.makeMove(white, bishopMove);
        assertTrue(ok, "Bishop should be able to move diagonally when the path is clear");

        ChessPiece[][] board = game.getPieceBoard();
        assertTrue(board[5][0] instanceof Bishop,
                "Bishop should now be at (5,0)");
    }

    // --------------------------------------------------------
    // Test 8: Queen diagonal movement (like a bishop)
    // --------------------------------------------------------
    @Test
    void testQueenDiagonalMovement() {
        // Free diagonal path for queen at (7,3) by moving pawn at (6,4)
        game.makeMove(white, new ChessMove(new Position(6, 4), new Position(4, 4)));
        game.makeMove(black, new ChessMove(new Position(1, 0), new Position(2, 0))); // black random move

        // Queen moves from (7,3) to (5,5)
        ChessMove queenMove = new ChessMove(
                new Position(7, 3),
                new Position(5, 5)
        );

        boolean ok = game.makeMove(white, queenMove);
        assertTrue(ok, "Queen should be able to move diagonally like a bishop");

        ChessPiece[][] board = game.getPieceBoard();
        assertTrue(board[5][5] instanceof Queen,
                "Queen should now be at (5,5)");
    }

    // --------------------------------------------------------
    // Test 9: Queen straight-line movement (like a rook)
    // --------------------------------------------------------
    @Test
    void testQueenStraightMovement() {
        // Free vertical path for queen by moving pawn at (6,3)
        game.makeMove(white, new ChessMove(new Position(6, 3), new Position(4, 3)));
        game.makeMove(black, new ChessMove(new Position(1, 0), new Position(2, 0))); // black random move

        // Queen moves one square up from (7,3) to (6,3)
        ChessMove queenMove = new ChessMove(
                new Position(7, 3),
                new Position(6, 3)
        );

        boolean ok = game.makeMove(white, queenMove);
        assertTrue(ok, "Queen should be able to move vertically like a rook");

        ChessPiece[][] board = game.getPieceBoard();
        assertTrue(board[6][3] instanceof Queen,
                "Queen should now be at (6,3)");
    }

    // --------------------------------------------------------
    // Test 10: Pawn diagonal capture
    // --------------------------------------------------------
    @Test
    void testPawnDiagonalCapture() {
        // White pawn at (6,3) -> (4,3)
        game.makeMove(white, new ChessMove(new Position(6, 3), new Position(4, 3)));

        // Black pawn at (1,4) -> (3,4)
        game.makeMove(black, new ChessMove(new Position(1, 4), new Position(3, 4)));

        // White pawn captures diagonally from (4,3) -> (3,4)
        ChessMove captureMove = new ChessMove(
                new Position(4, 3),
                new Position(3, 4)
        );

        boolean ok = game.makeMove(white, captureMove);
        assertTrue(ok, "Pawn should be able to capture diagonally");

        ChessPiece[][] board = game.getPieceBoard();
        assertTrue(board[3][4] instanceof Pawn &&
                        board[3][4].getColor().equalsIgnoreCase("white"),
                "White pawn should now be at (3,4) after capture");
    }
}
