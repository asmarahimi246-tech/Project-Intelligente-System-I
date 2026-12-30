package app.games.common.player;

import app.games.common.move.Move;
import app.games.common.move.PlayerInput;
import app.network.Client;

/**
 * A OnlinePlayer
 */
public class OnlinePlayer implements Player {
    private String name;
    private Client client;
    private PlayerInput input;

    /**
     * Makes a online player
     * @param input the input for a player
     */
    public OnlinePlayer(PlayerInput input) {
        this.input = input;
    }
    // TODO: get input from server/network connection


    /**
     * Sets the client
     * 
     * @param client the client to set it too
     */
    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public Move getMove() {
        return null;
    }

    @Override
    public void setName(String name) {

    }

}