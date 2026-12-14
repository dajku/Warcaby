package pl.warcaby.client;

import pl.warcaby.protocol.Protocol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Punkt startowy klienta konsolowego.
 */
public final class ClientMain {

    private ClientMain() {
    }

    /**
     * Uruchamia klienta.
     *
     * @param args argumenty wywolania (nieuzywane)
     */
    public static void main(String[] args) {
        try (Socket socket = new Socket(Protocol.HOST, Protocol.PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in);
             BufferedReader in =
                     new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            new Thread(new ServerListener(in)).start();

            System.out.println("Połączono z serwerem. Wpisuj ruchy w " +
                    "formacie: A3-B4. Quit kończy grę.");

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.equalsIgnoreCase("quit")) {
                    out.println(Protocol.QUIT);
                    break;
                } else if (line.isEmpty()) {
                    continue;
                } else {
                    out.println(Protocol.MOVE + " " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Nie można połączyć się z serwerem: " + e.getMessage());
        }
    }
}
