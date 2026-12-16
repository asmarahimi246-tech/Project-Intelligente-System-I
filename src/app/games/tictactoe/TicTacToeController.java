package app.games.tictactoe;

import app.games.common.game.GameController;
import app.games.common.game.GameModel;
import app.games.common.game.GameView;

/**
 * Controls a tic tac toe game
 */
public class TicTacToeController extends GameController {

    /**
     * Makes a tic tac toe game controller
     * 
     * @param model the model
     * @param view the view
    */
    public TicTacToeController(GameModel model,
                               GameView view) {
        super(model,view);
    }
}