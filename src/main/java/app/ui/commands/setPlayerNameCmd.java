package app.ui.commands;

import app.games.common.move.PlayerInput;

public class setPlayerNameCmd implements ParamCommand<String> {
    private final PlayerInput playerInput;

    public setPlayerNameCmd(PlayerInput playerInput) {
        this.playerInput = playerInput;
    }

    @Override
    public void execute(String name) {
        playerInput.submitName(name);
    }
}