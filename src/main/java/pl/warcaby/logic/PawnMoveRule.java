package pl.warcaby.logic;

import java.util.Optional;
import pl.warcaby.model.Board;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Piece;
import pl.warcaby.model.PieceType;
import pl.warcaby.model.Position;

/**
 * Regula ruchu zwyklego piona:
 * - ruch o 1 pole po przekatnej do przodu na wolne ciemne pole,
 * - pojedyncze bicie o 2 pola po przekatnej (do przodu lub do tylu) nad pionem przeciwnika.
 */
public final class PawnMoveRule implements MoveRule {

    private static final int STEP_DISTANCE = 1;
    private static final int CAPTURE_DISTANCE = 2;

    @Override
    public boolean supports(Piece piece) {
        return piece != null && piece.getType() == PieceType.PAWN;
    }

    @Override
    public MoveResult validate(Board board, Move move, Color playerColor) {
        Position from = move.getFrom();
        Position to = move.getTo();

        if (!from.isDarkSquare() || !to.isDarkSquare()) {
            return MoveResult.invalid("Ruch dozwolony tylko po ciemnych polach");
        }

        Optional<Piece> movingOpt = board.getPiece(from);
        if (movingOpt.isEmpty()) {
            return MoveResult.invalid("Brak piona na polu startowym " + from);
        }

        Piece movingPiece = movingOpt.get();
        if (movingPiece.getColor() != playerColor) {
            return MoveResult.invalid("Na polu startowym stoi pion przeciwnika");
        }

        if (!board.getField(to).isEmpty()) {
            return MoveResult.invalid("Pole docelowe " + to + " jest zajete");
        }

        int dRow = to.getRow() - from.getRow();
        int dCol = to.getCol() - from.getCol();
        int absRow = Math.abs(dRow);
        int absCol = Math.abs(dCol);

        if (absRow != absCol) {
            return MoveResult.invalid("Pion moze poruszac sie wylacznie po przekatnej");
        }

        if (absRow == STEP_DISTANCE) {
            return validateSimpleStep(dRow, playerColor);
        }

        if (absRow == CAPTURE_DISTANCE) {
            return validateSingleCapture(board, from, dRow, dCol, playerColor);
        }

        return MoveResult.invalid("Nieprawidlowa odleglosc ruchu piona");
    }

    private MoveResult validateSimpleStep(int dRow, Color playerColor) {
        int forwardDirection = (playerColor == Color.WHITE) ? 1 : -1;
        if (dRow != forwardDirection) {
            return MoveResult.invalid("Zwykly pion bez bicia moze poruszac sie tylko do przodu");
        }
        return MoveResult.validMove();
    }

    private MoveResult validateSingleCapture(
            Board board, Position from, int dRow, int dCol, Color playerColor) {
        int midRow = from.getRow() + (dRow / 2);
        int midCol = from.getCol() + (dCol / 2);
        Position middlePos = new Position(midRow, midCol);

        Optional<Piece> jumpedOpt = board.getPiece(middlePos);
        if (jumpedOpt.isEmpty()) {
            return MoveResult.invalid("Brak piona do zbicia na polu " + middlePos);
        }

        if (jumpedOpt.get().getColor() == playerColor) {
            return MoveResult.invalid("Nie mozna zbic wlasnego piona");
        }

        return MoveResult.validCapture(middlePos);
    }
}