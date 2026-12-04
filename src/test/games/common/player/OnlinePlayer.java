package test.games.common.player;

import test.games.common.game.Move;
import test.network.Client;

public class OnlinePlayer implements Player {
    private String name;
    private Client client;

    public OnlinePlayer() {}
    // TODO: get input from server/app.network connection

    @Override
    public Move getMove() {
        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public void setClient(Client client) {
        this.client = client;
    }

}