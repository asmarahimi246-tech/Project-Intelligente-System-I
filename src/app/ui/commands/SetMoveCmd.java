package app.ui.commands;

import app.games.common.move.Move;
import app.games.common.move.PlayerInput;

public class SetMoveCmd implements ParamCommand<Move> {

    private final PlayerInput playerInput;

    public SetMoveCmd(PlayerInput playerInput) {
        this.playerInput = playerInput;
    }

    @Override
    public void execute(Move move) {
        playerInput.submitMove(move);
    }
}