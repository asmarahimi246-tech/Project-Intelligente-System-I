package app.games.common.game;

import app.games.common.player.Player;
import app.ui.gamedisplay.GameDisplay;

// TODO: display game state/info
/**
 * The view of a game
 */
public interface GameView {

    void setDisplay(GameDisplay display);
    /**
     * Displays the board
     *
     * @param board
     */
    void displayBoard(char[] board);

    /**
     * Dsiplays a prompt
     *
     * @param prompt prompt to user
     */
    void displayPrompt(String prompt);

    /**
     * Displays the winner
     *
     * @param winner player who won
     */
    void displayWinner(Player winner);

    /**
     * Displays a message
     *
     * @param message message to display
     */
    void displayMessage(String message);

    /**
     * Displays an error message
     *
     * @param error error to display
     */
    void displayError(String error);

    /**
     * Displays the name of the player that can currently move
     *
     * @param playerName the name of the player
     */
    void displayPlayerToMove(String playerName);
}