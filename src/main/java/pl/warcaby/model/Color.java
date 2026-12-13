package pl.warcaby.model;

/**
 * Kolor gracza oraz pionow.
 */
public enum Color {
    /** Biale piony. */
    WHITE,
    /** Czarne piony. */
    BLACK;

    /**
     * Zwraca kolor przeciwnika.
     *
     * @return przeciwny kolor
     */
    public Color opposite() {
        return this == WHITE ? BLACK : WHITE;
    }
}