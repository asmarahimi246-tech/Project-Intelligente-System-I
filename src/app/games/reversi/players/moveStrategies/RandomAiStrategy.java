package app.games.reversi.players.moveStrategies;

import java.util.ArrayList;
import java.util.Collections;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.move.Move;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.reversi.model.ReversiMove;

/**
 * RandomAiStrategy
 */
public class RandomAiStrategy implements MoveSrategy {

    @Override
    public Move getMove(Board board, Player player) {
        // shufle moves
        ArrayList<Tile> validMoves = board.getValidTilesToPlaceOn(player);
        Collections.shuffle(validMoves);

        // get the top move
        Tile toPlaceOn = validMoves.get(0);
        ReversiMove move = new ReversiMove(toPlaceOn.position);

        return move;
    }
}
