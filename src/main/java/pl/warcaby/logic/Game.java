package pl.warcaby.logic;

import java.util.Objects;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Piece;
import pl.warcaby.model.Position;

/**
 * Glowna klasa zarzadzajaca stanem partii warcabow, turami oraz wykonywaniem ruchow.
 */
public final class Game {

    private final Board board;
    private final MoveValidator moveValidator;
    private Color currentTurn;

    /**
     * Tworzy nowa gre z rozstawieniem poczatkowym.
     */
    public Game() {
        this(BoardFactory.createInitialBoard(), new MoveValidator(), Color.WHITE);
    }

    /**
     * Tworzy gre z podana plansza i kolorem rozpoczynajacym.
     *
     * @param board        plansza startowa
     * @param startingTurn kolor gracza rozpoczynajacego
     */
    public Game(Board board, Color startingTurn) {
        this(board, new MoveValidator(), startingTurn);
    }

    /**
     * Tworzy gre z zaleznosciami.
     *
     * @param board         plansza startowa
     * @param moveValidator walidator ruchow
     * @param startingTurn  kolor gracza rozpoczynajacego
     */
    public Game(Board board, MoveValidator moveValidator, Color startingTurn) {
        this.board = Objects.requireNonNull(board, "Plansza nie moze byc null");
        this.moveValidator = Objects.requireNonNull(moveValidator, "Walidator nie moze byc null");
        this.currentTurn = Objects.requireNonNull(startingTurn, "Tura poczatkowa nie moze byc null");
    }

    /**
     * Zwraca kolor gracza, ktorego aktualnie jest tura.
     */
    public Color getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Zwraca aktualna plansze gry.
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Probuje wykonac ruch w imieniu podanego gracza.
     * Jesli ruch jest poprawny, aktualizuje plansze oraz zmienia ture na przeciwnika.
     *
     * @param move        ruch do wykonania
     * @param playerColor kolor gracza wysylajacego ruch
     * @return wynik wykonania ruchu (sukces lub powod odrzucenia)
     */
    public synchronized MoveResult applyMove(Move move, Color playerColor) {
        if (move == null || playerColor == null) {
            return MoveResult.invalid("Ruch oraz kolor gracza nie moga byc null");
        }

        if (playerColor != currentTurn) {
            return MoveResult.invalid("Teraz jest tura gracza: " + currentTurn);
        }

        MoveResult result = moveValidator.validate(board, move, playerColor);
        if (!result.isValid()) {
            return result;
        }

        executeValidMove(move, result);
        currentTurn = currentTurn.opposite();
        return result;
    }

    private void executeValidMove(Move move, MoveResult result) {
        Position from = move.getFrom();
        Position to = move.getTo();
        Piece piece = board.getPiece(from).orElseThrow();

        board.removePiece(from);
        result.getCapturedPosition().ifPresent(board::removePiece);
        board.setPiece(to, piece);
    }
}