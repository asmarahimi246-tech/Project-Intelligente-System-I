package test.games.tictactoe;

import org.jetbrains.annotations.NotNull;
import test.games.common.game.GameView;

public class TicTacToeView extends GameView {

    @Override
    public void displayBoard(char @NotNull [] board) {
        IO.println("""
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