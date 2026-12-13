package pl.warcaby.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

/**
 * Testy regul ruchu piona.
 */
class PawnMoveRuleTest {

    private final PawnMoveRule rule = new PawnMoveRule();

    @Test
    void shouldAllowWhitePawnForwardDiagonalMove() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("A3");
        Position to = Position.fromAlgebraic("B4");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));

        MoveResult result = rule.validate(board, new Move(from, to), Color.WHITE);

        assertTrue(result.isValid());
        assertFalse(result.isCapture());
    }

    @Test
    void shouldAllowBlackPawnForwardDiagonalMove() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("D6");
        Position to = Position.fromAlgebraic("C5");
        board.setPiece(from, new Piece(Color.BLACK, PieceType.PAWN));

        MoveResult result = rule.validate(board, new Move(from, to), Color.BLACK);

        assertTrue(result.isValid());
        assertFalse(result.isCapture());
    }

    @Test
    void shouldRejectBackwardMoveWithoutCapture() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("B4");
        Position to = Position.fromAlgebraic("A3");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));

        MoveResult result = rule.validate(board, new Move(from, to), Color.WHITE);

        assertFalse(result.isValid());
    }

    @Test
    void shouldAllowForwardCaptureOverOpponentPawn() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("C3");
        Position enemy = Position.fromAlgebraic("D4");
        Position to = Position.fromAlgebraic("E5");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));
        board.setPiece(enemy, new Piece(Color.BLACK, PieceType.PAWN));

        MoveResult result = rule.validate(board, new Move(from, to), Color.WHITE);

        assertTrue(result.isValid());
        assertTrue(result.isCapture());
        assertEquals(enemy, result.getCapturedPosition().orElseThrow());
    }

    @Test
    void shouldAllowBackwardCaptureOverOpponentPawn() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("E5");
        Position enemy = Position.fromAlgebraic("D4");
        Position to = Position.fromAlgebraic("C3");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));
        board.setPiece(enemy, new Piece(Color.BLACK, PieceType.PAWN));

        MoveResult result = rule.validate(board, new Move(from, to), Color.WHITE);

        assertTrue(result.isValid());
        assertTrue(result.isCapture());
        assertEquals(enemy, result.getCapturedPosition().orElseThrow());
    }

    @Test
    void shouldRejectCaptureOverOwnPawnOrEmptySquare() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("C3");
        Position middle = Position.fromAlgebraic("D4");
        Position to = Position.fromAlgebraic("E5");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));

        // Puste pole posrednie
        assertFalse(rule.validate(board, new Move(from, to), Color.WHITE).isValid());

        // Wlasny pion na polu posrednim
        board.setPiece(middle, new Piece(Color.WHITE, PieceType.PAWN));
        assertFalse(rule.validate(board, new Move(from, to), Color.WHITE).isValid());
    }

    @Test
    void shouldRejectMoveToOccupiedSquare() {
        Board board = BoardFactory.createEmptyBoard();
        Position from = Position.fromAlgebraic("A3");
        Position to = Position.fromAlgebraic("B4");
        board.setPiece(from, new Piece(Color.WHITE, PieceType.PAWN));
        board.setPiece(to, new Piece(Color.BLACK, PieceType.PAWN));

        assertFalse(rule.validate(board, new Move(from, to), Color.WHITE).isValid());
    }
}