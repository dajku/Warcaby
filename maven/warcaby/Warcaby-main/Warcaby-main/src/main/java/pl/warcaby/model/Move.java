package pl.warcaby.model;

import java.util.Objects;

/**
 * Reprezentuje pojedynczy ruch z pola poczatkowego na pole docelowe.
 */
public final class Move {

    private final Position from;
    private final Position to;

    /**
     * Tworzy ruch pomiedzy dwoma polami.
     *
     * @param from pole startowe
     * @param to   pole docelowe
     */
    public Move(Position from, Position to) {
        this.from = Objects.requireNonNull(from, "Pole startowe nie moze byc null");
        this.to = Objects.requireNonNull(to, "Pole docelowe nie moze byc null");
    }

    /**
     * Zwraca pole startowe ruchu.
     *
     * @return pole startowe
     */
    public Position getFrom() {
        return from;
    }

    /**
     * Zwraca pole docelowe ruchu.
     *
     * @return pole docelowe
     */
    public Position getTo() {
        return to;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Move other)) {
            return false;
        }
        return from.equals(other.from) && to.equals(other.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    @Override
    public String toString() {
        return from.toAlgebraic() + "-" + to.toAlgebraic();
    }
}