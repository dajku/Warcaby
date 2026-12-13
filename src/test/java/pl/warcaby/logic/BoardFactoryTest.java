package pl.warcaby.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

/**
 * Testy klasy BoardFactory.
 */
class BoardFactoryTest {

    @Test
    void shouldCreateInitialBoardWithTwelveWhiteAndTwelveBlackPawnsOnDarkSquares() {
        Board board = BoardFactory.createInitialBoard();
        int whiteCount = 0;
        int blackCount = 0;
        int darkSquaresCount = 0;

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                Position pos = new Position(row, col);
                if (pos.isDarkSquare()) {
                    darkSquaresCount++;
                }
                if (board.getPiece(pos).isPresent()) {
                    Piece piece = board.getPiece(pos).get();
                    assertTrue(pos.isDarkSquare(), "Pion musi stac na ciemnym polu: " + pos);
                    assertEquals(PieceType.PAWN, piece.getType());
                    if (piece.getColor() == Color.WHITE) {
                        whiteCount++;
                        assertTrue(row <= 2);
                    } else {
                        blackCount++;
                        assertTrue(row >= 5);
                    }
                }
            }
        }

        assertEquals(32, darkSquaresCount);
        assertEquals(12, whiteCount);
        assertEquals(12, blackCount);
    }

    @Test
    void shouldCreateEmptyBoard() {
        Board board = BoardFactory.createEmptyBoard();
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                assertTrue(board.getField(new Position(row, col)).isEmpty());
            }
        }
    }
}