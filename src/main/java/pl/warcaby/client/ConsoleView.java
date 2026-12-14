package pl.warcaby.client;

/**
 * Rysuje planszę w konsoli na podstawie 64 znaków z wiadomości BOARD.
 */
public final class ConsoleView {

    private ConsoleView() {
    }

    public static void printBoard(String board) {
        if (board.length() != 64) {
            System.out.println(board);
            return;
        }
        System.out.println("  A B C D E F G H");
        for (int r = 0; r < 8; r++) {
            System.out.print((8 - r) + " ");
            for (int c = 0; c < 8; c++) {
                System.out.print(board.charAt(r * 8 + c) + " ");
            }
            System.out.println((8 - r));
        }
        System.out.println("  A B C D E F G H");

    }
}
