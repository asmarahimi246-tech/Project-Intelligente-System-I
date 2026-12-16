package app.games.common.game;

import app.games.common.player.Player;

// TODO: display game state/info
public abstract class GameView {

    public abstract void displayBoard(char[] board);

    // player's name NOT their symbol
    void displayPlayerToMove(String playerName) {
        System.out.println("Player to move: " + playerName);
    }

    // invalid move
    void displayInvalidMove() {
        System.out.println("Invalid move");
    }

    // win/loss/draw
    void displayGameResult(GameResult result,
                           Player currentPlayer) {
        String resultPrint = result.toString();
        String playerPrint = currentPlayer.getName();

        System.out.printf("Game result: %s %s", playerPrint, resultPrint);
    }

    void displayPrompt(String prompt) {
        System.out.print(prompt);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}