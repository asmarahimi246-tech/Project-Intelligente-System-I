package app.games.reversi;

import app.games.common.game.GameController;
import app.games.common.game.GameModel;
import app.games.common.game.GameView;
import org.jetbrains.annotations.NotNull;

public class ReversiController extends GameController {

    public ReversiController(@NotNull GameModel model,
                             GameView view) {
        super(model, view);
    }

}