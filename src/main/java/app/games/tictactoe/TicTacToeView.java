package app.games.tictactoe;

import app.games.common.game.GameView;
import app.games.common.player.Player;
import app.ui.gamedisplay.GameDisplay;

/**
 * The view of a tic tac toe game
 */
public class TicTacToeView implements GameView {

    private GameDisplay display;

    public TicTacToeView() {
    }

    @Override
    public void setDisplay(GameDisplay display) {

        if (display == null) {
            throw new IllegalArgumentException(
                    "GameDisplay cannot be null"
            );
        }

        this.display = display;
    }

    @Override
    public void displayBoard(char[] board) {

        String formattedBoard = """
            [%s][%s][%s]
            [%s][%s][%s]
            [%s][%s][%s]
            """.formatted(
                board[0], board[1], board[2],
                board[3], board[4], board[5],
                board[6], board[7], board[8]
        );

        display.showBoard(formattedBoard);
    }

    @Override
    public void displayPrompt(String prompt) {
        display.showPrompt(prompt);
    }

    @Override
    public void displayWinner(Player winner) {
        display.showMessage("Winner: " + winner.getName());
    }

    @Override
    public void displayMessage(String message) {
        display.showMessage(message);
    }

    @Override
    public void displayError(String error) {
        display.showError(error);
    }

    @Override
    public void displayPlayerToMove(String playerName) {
        display.showMessage(playerName + "'s turn.");
    }
}