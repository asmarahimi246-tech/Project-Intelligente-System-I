package app.ui.commands;

import app.games.common.move.PlayerInput;

/**
 * A command to set the name of a player
 */
public class SetPlayerNameCmd implements ParamCommand<String> {
    private final PlayerInput playerInput;

    /**
     * Makes a command to set the name of a player
     * 
     * @param playerInput the player input
     */
    public SetPlayerNameCmd(PlayerInput playerInput) {
        this.playerInput = playerInput;
    }

    @Override
    public void execute(String name) {
        playerInput.submitName(name);
    }
}