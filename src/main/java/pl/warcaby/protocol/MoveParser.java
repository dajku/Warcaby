package pl.warcaby.protocol;

/**
 * Zamienia ruch wpisany przez gracza (np. "A3-B4") na indeksy planszy.
 * Sprawdza tylko format i zakres pol, czy ruch jest zgodny z zasadami - sprawdza logika gry.
 */
public final class MoveParser {

    private MoveParser() {
    }

    /**
     * @param text ruch w formacie A3-B4, wielkosc liter i spacje na brzegach nie maja znaczenia
     * @throws IllegalArgumentException gdy format jest zly albo pole jest poza plansza
     */
    public static ParsedMove parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Brak ruchu");
        }
        String move = text.trim().toUpperCase();
        if (move.length() != 5 || move.charAt(2) != '-') {
            throw new IllegalArgumentException("Zly format ruchu, przyklad: A3-B4");
        }

        int fromCol = parseColumn(move.charAt(0));
        int fromRow = parseRow(move.charAt(1));
        int toCol = parseColumn(move.charAt(3));
        int toRow = parseRow(move.charAt(4));
        return new ParsedMove(fromRow, fromCol, toRow, toCol);
    }

    private static int parseColumn(char c) {
        if (c < 'A' || c > 'H') {
            throw new IllegalArgumentException("Nie ma kolumny " + c + ", dozwolone A-H");
        }
        return c - 'A';
    }

    // rzedy na planszy sa numerowane od 1, a indeksy od 0
    private static int parseRow(char c) {
        if (c < '1' || c > '8') {
            throw new IllegalArgumentException("Nie ma rzedu " + c + ", dozwolone 1-8");
        }
        return c - '1';
    }
}
