package app.games.common.player;

import app.games.common.move.Move;
import app.games.common.move.PlayerInput;

public class LocalPlayer implements Player {
    private String name;
    private final PlayerInput input;
    private char symbol;

    public LocalPlayer(PlayerInput input) {
        this.input = input;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Move getMove() {
        return input.awaitMove();
    }


    public void setName() {
        this.name = input.awaitName();
    }

}