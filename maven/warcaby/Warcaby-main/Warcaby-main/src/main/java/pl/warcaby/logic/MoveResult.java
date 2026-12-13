package pl.warcaby.logic;

import java.util.Objects;
import java.util.Optional;
import pl.warcaby.model.Position;

/**
 * Wynik weryfikacji lub wykonania ruchu.
 */
public final class MoveResult {

    private final boolean valid;
    private final String errorMessage;
    private final Position capturedPosition;

    private MoveResult(boolean valid, String errorMessage, Position capturedPosition) {
        this.valid = valid;
        this.errorMessage = errorMessage;
        this.capturedPosition = capturedPosition;
    }

    /**
     * poprawne zwykle przesuniecia bez bicia.
     *
     * @return poprawny MoveResult
     */
    public static MoveResult validMove() {
        return new MoveResult(true, null, null);
    }

    /**
     * poprawny ruch z pojedynczym biciem.
     *
     * @param capturedPosition pozycja zbitego piona przeciwnika
     * @return poprawny MoveResult z informacja o zbitym pionie
     */
    public static MoveResult validCapture(Position capturedPosition) {
        Objects.requireNonNull(capturedPosition, "Pozycja zbitego piona nie moze byc null");
        return new MoveResult(true, null, capturedPosition);
    }

    /**
     * odrzucony ruch wraz z powodem bledu.
     *
     * @param reason opis bledu
     * @return niepoprawny MoveResult
     */
    public static MoveResult invalid(String reason) {
        Objects.requireNonNull(reason, "Powod bledu nie moze byc null");
        return new MoveResult(false, reason, null);
    }

    /**
     * Zwraca informacje, czy ruch byl legalny.
     *
     * @return true jesli ruch jest poprawny
     */
    public boolean isValid() {
        return valid;
    }

    /**
     * Zwraca informacje, czy ruch zakonczyl sie biciem.
     *
     * @return true jesli nastapilo bicie
     */
    public boolean isCapture() {
        return valid && capturedPosition != null;
    }

    /**
     * Zwraca powod odrzucenia ruchu.
     *
     * @return opis bledu
     */
    public Optional<String> getErrorMessage() {
        return Optional.ofNullable(errorMessage);
    }

    /**
     * Zwraca pozycje zbitego piona.
     *
     * @return pozycja zbitego piona
     */
    public Optional<Position> getCapturedPosition() {
        return Optional.ofNullable(capturedPosition);
    }
}