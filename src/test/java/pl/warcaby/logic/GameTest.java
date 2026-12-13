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
 * Testy klasy Game.
 */
class GameTest {

    @Test
    void shouldStartWithWhiteTurnAndAlternateTurnsAfterValidMoves() {
        Game game = new Game();
        assertEquals(Color.WHITE, game.getCurrentTurn());

        Move whiteMove = new Move(Position.fromAlgebraic("A3"), Position.fromAlgebraic("B4"));
        MoveResult firstResult = game.applyMove(whiteMove, Color.WHITE);
        assertTrue(firstResult.isValid());
        assertEquals(Color.BLACK, game.getCurrentTurn());
        assertTrue(game.getBoard().getPiece(Position.fromAlgebraic("A3")).isEmpty());
        assertTrue(game.getBoard().getPiece(Position.fromAlgebraic("B4")).isPresent());

        Move blackMove = new Move(Position.fromAlgebraic("D6"), Position.fromAlgebraic("C5"));
        MoveResult secondResult = game.applyMove(blackMove, Color.BLACK);
        assertTrue(secondResult.isValid());
        assertEquals(Color.WHITE, game.getCurrentTurn());
    }

    @Test
    void shouldRejectMoveWhenNotPlayersTurn() {
        Game game = new Game();
        Move blackMove = new Move(Position.fromAlgebraic("D6"), Position.fromAlgebraic("C5"));

        MoveResult result = game.applyMove(blackMove, Color.BLACK);

        assertFalse(result.isValid());
        assertEquals(Color.WHITE, game.getCurrentTurn());
        assertTrue(game.getBoard().getPiece(Position.fromAlgebraic("D6")).isPresent());
    }

    @Test
    void shouldRemoveCapturedPieceFromBoard() {
        Board board = BoardFactory.createEmptyBoard();
        Position whitePos = Position.fromAlgebraic("C3");
        Position blackPos = Position.fromAlgebraic("D4");
        Position targetPos = Position.fromAlgebraic("E5");
        board.setPiece(whitePos, new Piece(Color.WHITE, PieceType.PAWN));
        board.setPiece(blackPos, new Piece(Color.BLACK, PieceType.PAWN));

        Game game = new Game(board, Color.WHITE);
        MoveResult result = game.applyMove(new Move(whitePos, targetPos), Color.WHITE);

        assertTrue(result.isValid());
        assertTrue(result.isCapture());
        assertTrue(game.getBoard().getPiece(whitePos).isEmpty());
        assertTrue(game.getBoard().getPiece(blackPos).isEmpty());
        assertEquals(Color.WHITE, game.getBoard().getPiece(targetPos).orElseThrow().getColor());
        assertEquals(Color.BLACK, game.getCurrentTurn());
    }
}