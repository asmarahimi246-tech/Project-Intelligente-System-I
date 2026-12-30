package app.games.reversi;

import app.games.common.game.GameModel;

/**
 * The model for a reversi game
 * 
 * contains rules
 * Store the boardObj
 * Keep track of the current player (X or O)
 * Check if a move is valid
 * Place a player's symbol on the boardObj
 * Check if someone has won
 * Check if the game is a draw
 * Keep track of if the game is over
 */
public class ReversiModel extends GameModel {

    @Override
    protected boolean isGameOver() {
        return false;
    }

    @Override
    protected boolean isWinningMove(char symbol) {
        return false;
    }

    @Override
    public GameResult checkGameResult() {
        return null;
    }
}