package app.ui.commands;

import app.games.common.move.Move;
import app.games.common.move.PlayerInput;

/**
 * A command to set the playerinput used to submit a move
 */
public class SetMoveCmd implements ParamCommand<Move> {

    private final PlayerInput playerInput;

    /**
     * Makes a command to set the playerinput used to  submit a move
     * 
     * @param playerInput the playerinput used to submit a move
     */
    public SetMoveCmd(PlayerInput playerInput) {
        this.playerInput = playerInput;
    }

    @Override
    public void execute(Move move) {
        playerInput.submitMove(move);
    }
}