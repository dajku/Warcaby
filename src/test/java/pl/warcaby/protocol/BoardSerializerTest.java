package pl.warcaby.protocol;

import org.junit.jupiter.api.Test;
import pl.warcaby.logic.BoardFactory;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoardSerializerTest {

    @Test
    void emptyBoardIsAllDots() {
        String text = BoardSerializer.toText(BoardFactory.createEmptyBoard());

        assertEquals(".".repeat(64), text);
    }

    @Test
    void serializesInitialBoard() {
        String expected = ".b.b.b.b"   // rzad 8
                + "b.b.b.b."           // rzad 7
                + ".b.b.b.b"           // rzad 6
                + "........"           // rzad 5
                + "........"           // rzad 4
                + "w.w.w.w."           // rzad 3
                + ".w.w.w.w"           // rzad 2
                + "w.w.w.w.";          // rzad 1

        assertEquals(expected, BoardSerializer.toText(BoardFactory.createInitialBoard()));
    }

    @Test
    void firstCharacterIsTopLeftCorner() {
        Board board = BoardFactory.createEmptyBoard();
        board.setPiece(new Position(7, 0), new Piece(Color.WHITE, PieceType.PAWN)); // A8

        assertEquals('w', BoardSerializer.toText(board).charAt(0));
    }

    @Test
    void bottomRowIsAtTheEnd() {
        Board board = BoardFactory.createEmptyBoard();
        board.setPiece(new Position(0, 0), new Piece(Color.WHITE, PieceType.PAWN)); // A1

        // rzad 1 jest ostatni: 7 rzedow po 8 znakow przed nim
        assertEquals('w', BoardSerializer.toText(board).charAt(56));
    }

    @Test
    void kingIsUppercase() {
        Board board = BoardFactory.createEmptyBoard();
        board.setPiece(new Position(7, 0), new Piece(Color.BLACK, PieceType.KING));

        assertEquals('B', BoardSerializer.toText(board).charAt(0));
    }
}
