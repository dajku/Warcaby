package pl.warcaby.model;

import java.util.Objects;

/**
 * Niezmienna wspolrzedna pola na planszy 8x8.
 * wiersz (row): 0..7
 * kolumna (col): 0..7
 */
public final class Position {

    /** Rozmiar boku planszy. */
    public static final int BOARD_SIZE = 8;

    private final int row;
    private final int col;

    /**
     * Tworzy pozycje na podstawie indeksow (0..7).
     *
     * @param row indeks wiersza (0 = rzad 1, 7 = rzad 8)
     * @param col indeks kolumny (0 = A, 7 = H)
     */
    public Position(int row, int col) {
        if (!isValid(row, col)) {
            throw new IllegalArgumentException(
                    "Pozycja poza zakresem planszy 8x8: (" + row + ", " + col + ")");
        }
        this.row = row;
        this.col = col;
    }

    /**
     * Sprawdza, czy podane wspolrzedne mieszcza sie na planszy 8x8.
     *
     * @param row indeks wiersza
     * @param col indeks kolumny
     * @return true jesli wspolrzedne sa poprawne
     */
    public static boolean isValid(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE;
    }

    /**
     * Tworzy pozycje z notacji "A3" lub "b4".
     *
     * @param notation tekstowy zapis pola (np. "A3")
     * @return obiekt Position
     */
    public static Position fromAlgebraic(String notation) {
        if (notation == null || notation.trim().length() != 2) {
            throw new IllegalArgumentException("Niepoprawny format pola: " + notation);
        }
        String trimmed = notation.trim().toUpperCase();
        char colChar = trimmed.charAt(0);
        char rowChar = trimmed.charAt(1);

        int col = colChar - 'A';
        int row = rowChar - '1';
        if (!isValid(row, col)) {
            throw new IllegalArgumentException("Pole poza plansza: " + notation);
        }
        return new Position(row, col);
    }

    /**
     * Zwraca indeks wiersza (0..7).
     *
     * @return indeks wiersza
     */
    public int getRow() {
        return row;
    }

    /**
     * Zwraca indeks kolumny (0..7).
     *
     * @return indeks kolumny
     */
    public int getCol() {
        return col;
    }

    /**
     * Sprawdza, czy pole jest ciemne.
     *
     * @return true jesli pole jest ciemne
     */
    public boolean isDarkSquare() {
        return (row + col) % 2 == 0;
    }

    /**
     * Zwraca reprezentacje pozycji w notacji (np. "A3").
     *
     * @return zapis pola, np. "A3"
     */
    public String toAlgebraic() {
        char colChar = (char) ('A' + col);
        char rowChar = (char) ('1' + row);
        return "" + colChar + rowChar;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Position other)) {
            return false;
        }
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return toAlgebraic();
    }
}