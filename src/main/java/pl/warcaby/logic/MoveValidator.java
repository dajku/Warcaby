package pl.warcaby.logic;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Piece;

/**
 * Weryfikuje poprawnosc ruchu na planszy.
 */
public final class MoveValidator {

    private final List<MoveRule> rules;

    /**
     * Tworzy walidator z domyslnym zestawem regul.
     */
    public MoveValidator() {
        this(List.of(new PawnMoveRule()));
    }

    /**
     * Tworzy walidator z podana lista regul ruchu.
     *
     * @param rules lista regul
     */
    public MoveValidator(List<MoveRule> rules) {
        Objects.requireNonNull(rules, "Lista regul nie moze byc null");
        this.rules = List.copyOf(rules);
    }

    /**
     * Sprawdza, czy ruch jest poprawny dla danego gracza na podanej planszy.
     *
     * @param board       aktualna plansza
     * @param move        proponowany ruch
     * @param playerColor kolor gracza wykonujacego ruch
     * @return wynik walidacji ruchu
     */
    public MoveResult validate(Board board, Move move, Color playerColor) {
        if (board == null || move == null || playerColor == null) {
            return MoveResult.invalid("Parametry ruchu nie moga byc null");
        }

        Optional<Piece> pieceOpt = board.getPiece(move.getFrom());
        if (pieceOpt.isEmpty()) {
            return MoveResult.invalid("Brak piona na polu " + move.getFrom());
        }

        Piece piece = pieceOpt.get();
        for (MoveRule rule : rules) {
            if (rule.supports(piece)) {
                return rule.validate(board, move, playerColor);
            }
        }

        return MoveResult.invalid("Brak reguly obslugujacej pion typu " + piece.getType());
    }
}