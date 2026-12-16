package app.games.tictactoe;

import app.games.common.game.GameView;

/**
 * The view of a tic tac toe game
 */
public class TicTacToeView extends GameView {

    @Override
    public void displayBoard(char [] board) {
        System.out.println("""
        [%s][%s][%s]
        [%s][%s][%s]
        [%s][%s][%s]
        """.formatted(
                        board[0], board[1], board[2],
                        board[3], board[4], board[5],
                        board[6], board[7], board[8]
                )
        );
    }
}