package pl.warcaby.protocol;

/**
 * Stale protokolu tekstowego miedzy klientem a serwerem.
 * Jedna wiadomosc to jedna linia: komenda, spacja, opcjonalne argumenty.
 */
public final class Protocol {

    public static final String HOST = "localhost";
    public static final int PORT = 4444;

    // klient -> serwer

    /** MOVE A3-B4 */
    public static final String MOVE = "MOVE";
    /** gracz poddaje sie i opuszcza gre */
    public static final String QUIT = "QUIT";

    // serwer -> klient

    /** WELCOME WHITE albo WELCOME BLACK - kolor przydzielony graczowi */
    public static final String WELCOME = "WELCOME";
    /** pierwszy gracz czeka, az dolaczy drugi */
    public static final String WAITING = "WAITING";
    /** BOARD i 64 znaki planszy, wiersz po wierszu od gory */
    public static final String BOARD = "BOARD";
    public static final String YOUR_TURN = "YOUR_TURN";
    public static final String OPPONENT_TURN = "OPPONENT_TURN";
    /** MOVED A3-B4 - ruch zaakceptowany, wysylany do obu graczy */
    public static final String MOVED = "MOVED";
    /** INVALID powod - ruch odrzucony, wysylany tylko do gracza, ktory go wykonal */
    public static final String INVALID = "INVALID";
    public static final String OPPONENT_LEFT = "OPPONENT_LEFT";

    private Protocol() {
    }
}
