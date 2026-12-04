package test.games.reversi;

import org.jetbrains.annotations.NotNull;
import test.games.common.game.GameController;
import test.games.common.game.GameModel;
import test.games.common.game.GameView;

public class ReversiController extends GameController {

    public ReversiController(@NotNull GameModel model,
                             GameView view) {
        super(model, view);
    }

}