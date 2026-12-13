package pl.warcaby.model;

import java.util.Objects;
import java.util.Optional;

/**
 * Reprezentuje pojedyncze pole na planszy.
 */
public final class Field {

    private final Position position;
    private final boolean dark;
    private Piece piece;

    /**
     * Tworzy puste pole na wskazanej pozycji.
     *
     * @param position wspolrzedne pola
     */
    public Field(Position position) {
        this.position = Objects.requireNonNull(position, "Pozycja pola nie moze byc null");
        this.dark = position.isDarkSquare();
        this.piece = null;
    }

    /**
     * Zwraca pozycje pola.
     *
     * @return pozycja pola
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Informuje, czy pole jest ciemne.
     *
     * @return true jesli pole jest ciemne
     */
    public boolean isDark() {
        return dark;
    }

    /**
     * Sprawdza, czy na polu nie stoi zaden pion.
     *
     * @return true jesli pole jest wolne
     */
    public boolean isEmpty() {
        return piece == null;
    }

    /**
     * Zwraca pion znajdujacy sie na polu.
     */
    public Optional<Piece> getPiece() {
        return Optional.ofNullable(piece);
    }

    /**
     * Ustawia pion na polu.
     *
     * @param piece pion do ustawienia lub null
     */
    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    /**
     * Tworzy kopie pola wraz z aktualnym pionem.
     *
     * @return skopiowane pole
     */
    public Field copy() {
        Field cloned = new Field(position);
        cloned.setPiece(piece);
        return cloned;
    }
}