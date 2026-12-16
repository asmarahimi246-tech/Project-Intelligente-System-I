package app.games.common.game;
// TODO: coordinate turns and game flow

import app.games.common.move.Move;
import app.games.common.player.Player;
import org.jetbrains.annotations.NotNull;

public abstract class GameController {

    private char[] board;
    GameModel model;
    GameView view;
    private char[] currentBoard;

    public GameController(@NotNull GameModel model,
                          GameView view) {
        this.model = model;
        this.view = view;
        this.board = model.getBoard().board();
    }

    public void turn(Player player, int counter) {
        Move move;
        char symbol = model.currentSymbol;

            while (true) {
                view.displayPlayerToMove(player.getName());
                move = player.getMove();

                if (model.isValidMove(move)) {
                    break;
                }

                view.displayInvalidMove();
            }

            model.placeMove(move);
            view.displayBoard(updateBoard(symbol, move));

            while (counter >= 4) {
                if (model.isWinningMove(symbol)) {
                    return;
                }
                model.switchSymbol();
                counter++;
            }

        model.switchSymbol();
    }

    public char[] updateBoard(char symbol, Move move) {
        board[move.tile()-1] = symbol;
        return board;
    }


    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
}