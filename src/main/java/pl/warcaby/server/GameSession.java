package pl.warcaby.server;

import pl.warcaby.logic.Game;
import pl.warcaby.logic.MoveResult;
import pl.warcaby.model.Color;
import pl.warcaby.model.Move;
import pl.warcaby.model.Position;
import pl.warcaby.protocol.BoardSerializer;
import pl.warcaby.protocol.MoveParser;
import pl.warcaby.protocol.ParsedMove;
import pl.warcaby.protocol.Protocol;

/**
 * Jedna partia na serwerze: laczy dwoch graczy sieciowych z logika gry.
 * Ruchy sprawdza Game, ta klasa tylko przekazuje je dalej i rozsyla wyniki.
 */
public class GameSession {

    private final Game game;
    private final ClientHandler white;
    private final ClientHandler black;

    public GameSession(ClientHandler white, ClientHandler black) {
        this.white = white;
        this.black = black;
        this.game = new Game();
    }

    public void start() {
        white.send(Protocol.WELCOME + " WHITE");
        black.send(Protocol.WELCOME + " BLACK");
        sendBoard();
        sendTurns();
    }

    // synchronized - oba watki graczy moga wyslac ruch w tym samym momencie
    public synchronized void handleMove(ClientHandler player, String text) {
        try {
            ParsedMove parsed = MoveParser.parse(text);
            Move move = new Move(
                    new Position(parsed.getFromRow(), parsed.getFromCol()),
                    new Position(parsed.getToRow(), parsed.getToCol()));

            MoveResult result = game.applyMove(move, player.getColor());
            if (result.isValid()) {
                sendToBoth(Protocol.MOVED + " " + move);
                sendBoard();
                sendTurns();
            } else {
                player.send(Protocol.INVALID + " " + result.getErrorMessage().orElse("Niepoprawny ruch"));
            }
        } catch (IllegalArgumentException e) {
            // zly format ruchu, np. "A3B4" albo pole poza plansza
            player.send(Protocol.INVALID + " " + e.getMessage());
        }
    }

    public void playerLeft(ClientHandler player) {
        ClientHandler other = (player == white) ? black : white;
        other.send(Protocol.OPPONENT_LEFT);
    }

    private void sendTurns() {
        if (game.getCurrentTurn() == Color.WHITE) {
            white.send(Protocol.YOUR_TURN);
            black.send(Protocol.OPPONENT_TURN);
        } else {
            white.send(Protocol.OPPONENT_TURN);
            black.send(Protocol.YOUR_TURN);
        }
    }

    private void sendBoard() {
        sendToBoth(Protocol.BOARD + " " + BoardSerializer.toText(game.getBoard()));
    }

    private void sendToBoth(String message) {
        white.send(message);
        black.send(message);
    }
}
