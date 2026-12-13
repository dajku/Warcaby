package pl.warcaby.server;

import pl.warcaby.protocol.Protocol;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Punkt startowy serwera.
 */
public final class ServerMain {

    private ServerMain() {
    }

    /**
     * Uruchamia serwer.
     *
     * @param args argumenty wywolania (nieuzywane)
     */
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(Protocol.PORT)) {
            System.out.println("Serwer uruchomiony na porcie: " + Protocol.PORT);
            System.out.println("Czekam na gracza 1...");
            Socket player1 = server.accept();
            System.out.println("Gracz 1 (biały) się połączył");
            System.out.println("Czekam na gracza 2...");
            Socket player2 = server.accept();
            System.out.println("Gracz 2 (czarny) się połączył");
            System.out.println("Obaj gracze połączeni");

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
