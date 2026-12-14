package pl.warcaby.client;

import pl.warcaby.protocol.Protocol;

import java.io.BufferedReader;
import java.io.IOException;

/**
 * Watek klienta: odbiera wiadomosci z serwera i wypisuje je graczowi.
 */
public class ServerListener implements Runnable {
    private final BufferedReader in;

    public ServerListener(BufferedReader in) {
        this.in = in;
    }

    @Override
    public void run() {
        try {
            String line;
            while ((line = in.readLine()) != null) {
                handle(line);
            }
            System.out.println("Rozłączono z serwerem");
        } catch (IOException e) {
            System.out.println("Połączenie zamknięte");
        }
    }

    private void handle(String line) {
        String[] parts = line.split(" ", 2);
        String command = parts[0];
        String argument = (parts.length > 1) ? parts[1] : "";
        if (command.equals(Protocol.WAITING)) {
            System.out.println("Czekam na drugiego gracza...");
        } else if (command.equals(Protocol.WELCOME)) {
            System.out.println("Grasz kolorem: " + argument);
        } else if (command.equals(Protocol.BOARD)) {
            ConsoleView.printBoard(argument);
        } else if (command.equals(Protocol.YOUR_TURN)) {
            System.out.println("Twój ruch:");
        } else if (command.equals(Protocol.OPPONENT_TURN)) {
            System.out.println("Ruch przeciwnika, czekaj...");
        } else if (command.equals(Protocol.MOVED)) {
            System.out.println("Wykonano ruch: " + argument);
        } else if (command.equals(Protocol.INVALID)) {
            System.out.println("Niepoprawny ruch: " + argument);
        } else if (command.equals(Protocol.OPPONENT_LEFT)) {
            System.out.println("Przeciwnik opuścił grę. Wpisz quit, aby " +
                    "zakończyć.");
        } else {
            System.out.println(line);
        }
    }
}
