package pl.warcaby.server;

import pl.warcaby.model.Color;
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
            ClientHandler handler1 = new ClientHandler(player1, Color.WHITE);
            handler1.send(Protocol.WAITING);
            System.out.println("Gracz 1 (biały) się połączył");

            System.out.println("Czekam na gracza 2...");
            Socket player2 = server.accept();
            ClientHandler handler2 = new ClientHandler(player2, Color.BLACK);
            System.out.println("Gracz 2 (czarny) się połączył");

            GameSession session = new GameSession(handler1, handler2);
            handler1.setSession(session);
            handler2.setSession(session);
            session.start();

            // watki startuja dopiero teraz, zeby zaden ruch nie przyszedl przed utworzeniem sesji
            new Thread(handler1).start();
            new Thread(handler2).start();
            System.out.println("Gra rozpoczęta");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
