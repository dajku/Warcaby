package pl.warcaby.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.warcaby.model.Color;
import pl.warcaby.protocol.Protocol;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameSessionTest {
    private FakePlayer white;
    private FakePlayer black;
    private GameSession session;

    @BeforeEach
    void setUp() {
        white = new FakePlayer(Color.WHITE);
        black = new FakePlayer(Color.BLACK);
        session = new GameSession(white, black);
    }

    @Test
    void validMoveIsSentToBothPlayers() {
        session.handleMove(white, "C3-D4");
        assertTrue(white.getMessages().contains(Protocol.MOVED + " C3-D4"));
        assertTrue(black.getMessages().contains(Protocol.MOVED + " C3-D4"));
    }

    @Test
    void startSendsWelcomeAndTurns() {
        session.start();
        assertTrue(white.getMessages().contains(Protocol.WELCOME + " WHITE"));
        assertTrue(black.getMessages().contains(Protocol.WELCOME + " BLACK"));
        assertTrue(white.getMessages().contains(Protocol.YOUR_TURN));
        assertTrue(black.getMessages().contains(Protocol.OPPONENT_TURN));

    }

    @Test
    void moveOutOfTurnIsRejected() {
        session.handleMove(black, "B6-A5");
        assertTrue(black.lastMessage().startsWith(Protocol.INVALID));
        assertTrue(white.getMessages().isEmpty());
    }

    @Test
    void playerLeftNotifiesOpponent() {
        session.playerLeft(white);
        assertTrue(black.getMessages().contains(Protocol.OPPONENT_LEFT));
    }


}
