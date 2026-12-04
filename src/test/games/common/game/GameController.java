package test.games.common.game;
// TODO: coordinate turns and game flow

import org.jetbrains.annotations.NotNull;
import test.games.common.player.Player;

public abstract class GameController {

    protected GameModel model;
    protected GameView view;
    protected char[] board;

    public GameController(@NotNull GameModel model,
                          GameView view) {
        this.model = model;
        this.view = view;
    }

    public void turn(@NotNull Player player) {
        view.displayPlayerToMove(player.getName());

            Move move = player.getMove();

            if (model.isValidMove(move)) {
                model.placeMove(move);
                view.displayBoard(updateBoard(player, move));
            } else {
                view.displayInvalidMove();
            }

    }

    private char[] updateBoard(Player player, Move move) {

        return new char[]{};
    }
}