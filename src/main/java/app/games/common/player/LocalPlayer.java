package app.games.common.player;

import app.games.common.move.Move;
import app.games.common.move.PlayerInput;

/**
 * A LocalPlayer
 */
public class LocalPlayer implements Player {
    private String name;
    private final PlayerInput input;
    private char symbol;

    /**
     * Makes a local player
     * @param input the input for a player
     */
    public LocalPlayer(PlayerInput input) {
        this.input = input;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Move getMove() throws InterruptedException {
        return input.awaitMove();
    }

    public void setName() {
        this.name = input.awaitName();
    }

}