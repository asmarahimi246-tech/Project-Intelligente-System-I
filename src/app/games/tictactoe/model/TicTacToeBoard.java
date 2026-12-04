package app.games.tictactoe.model;

import app.games.framework.components.Board;
import app.games.framework.game.mathComponents.Vector2;

/**
 * TicTacToeBoard
 */
public class TicTacToeBoard extends Board {
    /**
     * Makes a 3 by 3 tic tac toe board
     */
    public TicTacToeBoard() {
        super(new Vector2(3, 3));
    }
}
