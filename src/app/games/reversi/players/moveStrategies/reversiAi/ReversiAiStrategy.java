package app.games.reversi.players.moveStrategies.reversiAi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.move.Move;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.reversi.model.ReversiMove;
import app.games.framework.components.BitboardFactory;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiBitboardController;

/**
 * RandomAiStrategy
 */
public class ReversiAiStrategy implements MoveSrategy {
    private long aiBoard;
    private long opponentBoard;
    private final ReversiBitboardController controller = new ReversiBitboardController();

    @Override
    public Move getMove(Board board, Player player) {
        // get the tiles of the ai using a predicate
        Predicate<Tile> aiPredicate = (Tile tile) -> {
            if (tile.getOwner() == player ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory aiBoardFactory = new BitboardFactory(board, aiPredicate);
        aiBoard = aiBoardFactory.getBoard();

        // get the tiles of the opponent using a predicate
        Predicate<Tile> opponentPredicate = (Tile tile) -> {
            if (tile.getOwner() != player && !tile.isEmpty()) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory opponentBoardFactory = new BitboardFactory(board, opponentPredicate);
        opponentBoard = opponentBoardFactory.getBoard();

        return null;
    }
}
