package pl.warcaby.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Reprezentuje kwadratowa plansze 8x8 do gry w warcaby.
 */
public final class Board {

    private final Field[][] fields;

    /**
     * Tworzy pusta plansze 8x8.
     */
    public Board() {
        this.fields = new Field[Position.BOARD_SIZE][Position.BOARD_SIZE];
        for (int row = 0; row < Position.BOARD_SIZE; row++) {
            for (int col = 0; col < Position.BOARD_SIZE; col++) {
                fields[row][col] = new Field(new Position(row, col));
            }
        }
    }

    /**
     * Zwraca pole na zadanej pozycji.
     *
     * @param position wspolrzedne pola
     * @return obiekt Field
     */
    public Field getField(Position position) {
        Objects.requireNonNull(position, "Pozycja nie moze byc null");
        return fields[position.getRow()][position.getCol()];
    }

    /**
     * Zwraca pion stojacy na zadanej pozycji.
     *
     * @param position wspolrzedne pola
     * @return Optional zawierajacy pion lub pusty
     */
    public Optional<Piece> getPiece(Position position) {
        return getField(position).getPiece();
    }

    /**
     * Ustawia pion na zadanej pozycji.
     *
     * @param position wspolrzedne pola
     * @param piece    pion do umieszczenia
     */
    public void setPiece(Position position, Piece piece) {
        getField(position).setPiece(piece);
    }

    /**
     * Usuwa pion z zadanej pozycji.
     *
     * @param position wspolrzedne pola
     */
    public void removePiece(Position position) {
        getField(position).setPiece(null);
    }

    /**
     * Zwraca rozmiar boku planszy (8).
     *
     * @return rozmiar planszy
     */
    public int getSize() {
        return Position.BOARD_SIZE;
    }

    /**
     * Tworzy kopie planszy.
     *
     * @return skopiowana plansza
     */
    public Board copy() {
        Board cloned = new Board();
        for (int row = 0; row < Position.BOARD_SIZE; row++) {
            for (int col = 0; col < Position.BOARD_SIZE; col++) {
                Position pos = new Position(row, col);
                cloned.setPiece(pos, getField(pos).getPiece().orElse(null));
            }
        }
        return cloned;
    }
}