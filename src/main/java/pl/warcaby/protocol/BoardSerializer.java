package pl.warcaby.protocol;

import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

import java.util.Optional;

/**
 * Zamienia plansze na 64 znaki do wyslania klientowi w wiadomosci BOARD.
 * Kolejnosc: od rzedu 8 do rzedu 1, w kazdym rzedzie od A do H.
 * Znaki: '.' puste pole, 'w'/'b' pion bialy/czarny, 'W'/'B' damka.
 */
public final class BoardSerializer {

    private BoardSerializer() {
    }

    public static String toText(Board board) {
        StringBuilder text = new StringBuilder();
        // od gory planszy, czyli od rzedu 8 (indeks 7)
        for (int row = Position.BOARD_SIZE - 1; row >= 0; row--) {
            for (int col = 0; col < Position.BOARD_SIZE; col++) {
                Optional<Piece> piece = board.getPiece(new Position(row, col));
                if (piece.isPresent()) {
                    text.append(symbol(piece.get()));
                } else {
                    text.append('.');
                }
            }
        }
        return text.toString();
    }

    private static char symbol(Piece piece) {
        char c = (piece.getColor() == Color.WHITE) ? 'w' : 'b';
        if (piece.getType() == PieceType.KING) {
            return Character.toUpperCase(c);
        }
        return c;
    }
}
