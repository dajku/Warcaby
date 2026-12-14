package pl.warcaby.server;

import pl.warcaby.model.Color;


public interface Player {
    void send(String message);

    Color getColor();
}
