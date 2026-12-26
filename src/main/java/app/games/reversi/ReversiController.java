package app.games.reversi;

import app.games.common.game.GameController;
import app.games.common.game.GameModel;
import app.games.common.game.GameView;

/**
 * Controlls a reversi game
 */
public class ReversiController extends GameController {

    /**
     * Makes a reversie game controller
     * 
     * @param model the model
     * @param view the view
    */
    public ReversiController(GameModel model,
                             GameView view) {
        super(model, view);
    }

}