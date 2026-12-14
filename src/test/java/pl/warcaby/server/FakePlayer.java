package pl.warcaby.server;

import pl.warcaby.model.Color;

import java.util.ArrayList;
import java.util.List;

public class FakePlayer implements Player {
    private final Color color;
    private final List<String> messages = new ArrayList<>();

    public FakePlayer(Color color) {
        this.color = color;
    }

    @Override
    public void send(String message) {
        messages.add(message);
    }

    @Override
    public Color getColor() {
        return color;
    }

    public List<String> getMessages() {
        return messages;
    }

    public String lastMessage() {
        return messages.getLast();
    }
}
