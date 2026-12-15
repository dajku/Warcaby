package pl.warcaby.server;

import pl.warcaby.model.Color;
import pl.warcaby.protocol.Protocol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Obsluga jednego gracza w osobnym watku: czyta jego wiadomosci i wysyla mu
 * odpowiedzi.
 */
public class ClientHandler implements Runnable, Player {

    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private final Color color;
    private GameSession session;

    public ClientHandler(Socket socket, Color color) throws IOException {
        this.socket = socket;
        this.color = color;
        this.in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));
        // true - kazdy println wysyla sie od razu
        this.out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void run() {
        try {
            String line;
            // readLine zwraca null, gdy gracz sie rozlaczy
            while ((line = in.readLine()) != null) {
                // "MOVE C3-D4" -> ["MOVE", "C3-D4"]
                String[] parts = line.split(" ", 2);
                if (parts[0].equals(Protocol.MOVE) && parts.length == 2) {
                    session.handleMove(this, parts[1]);
                } else if (parts[0].equals(Protocol.QUIT)) {
                    break;
                } else {
                    send(Protocol.INVALID + " Nieznana komenda");
                }
            }
        } catch (IOException e) {
            System.err.println("Błąd połączenia z graczem " + color + ": " + e.getMessage());
        } finally {
            System.out.println("Gracz " + color + " się rozłączył");
            session.playerLeft(this);
            try {
                socket.close();
            } catch (IOException ignored) {
                // gniazdo i tak jest juz nieuzywane
            }
        }
    }

    @Override
    public void send(String message) {
        out.println(message);
    }

    @Override
    public Color getColor() {
        return color;
    }

    // ustawiane osobno, bo handler pierwszego gracza powstaje przed sesja
    public void setSession(GameSession session) {
        this.session = session;
    }
}
