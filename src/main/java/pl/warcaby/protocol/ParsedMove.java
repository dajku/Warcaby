package pl.warcaby.protocol;

/**
 * Ruch odczytany z tekstu, jako indeksy planszy 0-7.
 * Wiersz 0 to rzad "1" (strona bialych), kolumna 0 to "A".
 */
public final class ParsedMove {

    private final int fromRow;
    private final int fromCol;
    private final int toRow;
    private final int toCol;

    public ParsedMove(int fromRow, int fromCol, int toRow, int toCol) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
    }

    public int getFromRow() {
        return fromRow;
    }

    public int getFromCol() {
        return fromCol;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToCol() {
        return toCol;
    }
}
