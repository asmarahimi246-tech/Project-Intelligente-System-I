package app.games.reversi.players.moveStrategies.reversiAi;

import java.util.ArrayList;
import java.util.Collections;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.move.Move;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.reversi.model.ReversiMove;

/**
 * RandomAiStrategy
 */
public class RandomAiStrategy implements MoveSrategy {

    @Override
    public Move getMove(Board board, Player player) {
        // shufle tiles
        ArrayList<Tile> validMoves = board.getValidTilesToPlaceOn(player);
        Collections.shuffle(validMoves);

        // get the top tile
        Tile toPlaceOn = validMoves.get(0);

        // valid tile to move
        int index = toPlaceOn.getId() - 1;
        int row = index / 8;
        int col = index % 8;

        Vector2 position = new Vector2(row, col);
        ReversiMove move = new ReversiMove(position);

        return move;
    }
}
