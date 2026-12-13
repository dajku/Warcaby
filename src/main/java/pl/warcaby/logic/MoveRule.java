package pl.warcaby.logic;

import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Piece;

/**
 * Interfejs reguly ruchu dla konkretnego typu piona.
 */
public interface MoveRule {

    /**
     * Sprawdza, czy regula obsluguje dany pion.
     *
     * @param piece pion wykonujacy ruch
     * @return true jesli regula dotyczy tego typu piona
     */
    boolean supports(Piece piece);

    /**
     * Sprawdza ruch piona na planszy.
     *
     * @param board       aktualny stan planszy
     * @param move        proponowany ruch
     * @param playerColor kolor gracza wykonujacego ruch
     * @return wynik weryfikacji ruchu
     */
    MoveResult validate(Board board, Move move, Color playerColor);
}