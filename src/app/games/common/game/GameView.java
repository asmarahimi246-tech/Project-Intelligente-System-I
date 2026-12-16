package app.games.common.game;

import app.games.common.player.Player;

// TODO: display game state/info
/**
 * The view of a game
 */
public abstract class GameView {

    /**
     * Displays the board
     * @param board
     */
    public abstract void displayBoard(char[] board);

    /**
     * Displays the name of the player that can currently move
     * 
     * @param playerName the name of the player
     */
    public void displayPlayerToMove(String playerName) {
        System.out.println("Player to move: " + playerName);
    }

    /**
     * Displays an invalid move
     */
    public void displayInvalidMove() {
        System.out.println("Invalid move");
    }

    /**
     * Displays the results of a ganme
     * 
     * @param result the results of the game
     * @param currentPlayer the current player
     */
    public void displayGameResult(GameResult result,
                           Player currentPlayer) {
        String resultPrint = result.toString();
        String playerPrint = currentPlayer.getName();

        System.out.printf("Game result: %s %s", playerPrint, resultPrint);
    }

    /**
     * Displays a prompt
     * 
     * @param prompt
     */
    public void displayPrompt(String prompt) {
        System.out.print(prompt);
    }

    /**
     * Displays a message
     * 
     * @param message the message to display
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }
}