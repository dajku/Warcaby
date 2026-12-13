package pl.warcaby.model;

import java.util.Objects;

/**
 * reprezentacja piona na planszy.
 */
public final class Piece {

    private final Color color;
    private final PieceType type;

    /**
     * Tworzy piona o podanym kolorze i typie.
     *
     * @param color kolor piona
     * @param type  typ piona
     */
    public Piece(Color color, PieceType type) {
        this.color = Objects.requireNonNull(color, "Kolor piona nie moze byc null");
        this.type = Objects.requireNonNull(type, "Typ piona nie moze byc null");
    }

    /**
     * Zwraca kolor piona.
     *
     * @return kolor piona
     */
    public Color getColor() {
        return color;
    }

    /**
     * Zwraca typ piona.
     *
     * @return typ piona
     */
    public PieceType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Piece other)) {
            return false;
        }
        return color == other.color && type == other.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, type);
    }

    @Override
    public String toString() {
        return color + "_" + type;
    }
}