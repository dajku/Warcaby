package pl.warcaby.logic;

import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

/**
 * Fabryka tworzaca plansze w standardowym ustawieniu poczatkowym lub puste.
 */
public final class BoardFactory {

    private static final int WHITE_START_ROW = 0;
    private static final int WHITE_END_ROW = 2;
    private static final int BLACK_START_ROW = 5;
    private static final int BLACK_END_ROW = 7;

    private BoardFactory() {
    }

    /**
     * Tworzy pusta plansze 8x8.
     */
    public static Board createEmptyBoard() {
        return new Board();
    }

    /**
     * Tworzy plansze z poczatkowym rozstawieniem 24 pionow:
     */
    public static Board createInitialBoard() {
        Board board = new Board();
        placePiecesInRows(board, WHITE_START_ROW, WHITE_END_ROW, Color.WHITE);
        placePiecesInRows(board, BLACK_START_ROW, BLACK_END_ROW, Color.BLACK);
        return board;
    }

    private static void placePiecesInRows(Board board, int startRow, int endRow, Color color) {
        for (int row = startRow; row <= endRow; row++) {
            for (int col = 0; col < Position.BOARD_SIZE; col++) {
                Position pos = new Position(row, col);
                if (pos.isDarkSquare()) {
                    board.setPiece(pos, new Piece(color, PieceType.PAWN));
                }
            }
        }
    }
}