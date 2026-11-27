package app.games.reversi.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;

/**
 * ReversiBoard
 */
public class ReversiBoard extends Board {

    /**
     * Makes a 8 by 8 reversi board
     */
    public ReversiBoard() {
        super(new Vector2(8, 8));
    }

    @Override
    public ArrayList<Tile> getValidTilesToPlaceOn(Player owner) {
        int width = dimensions.x();
        int height = dimensions.y();

        for (int row = 0; row < width; row++) {
            for (int col = 0; col < height; col++) {
                // check if the tile is empty
                if (board[row][col].isEmpty()) {
                    // check if its valid with a raycast


                }
            }
        }
        return null;
    }

    /**
     * Does a raycast starting from a specific position until it hits a pl ayer
     * 
     * @param position the position to start from
     * @param direction the direction the raycast travels in
     * @param owner the owner that the raycast hits
     * 
     * @return true if it hit the player
     */
    private boolean raycastForPlayer(Vector2 position, Vector2 direction, Player owner) {
        return false;
    }
    
    /**
     * Gets all the tiles that are adjecent to a specific tile
     * 
     * Usefull for flipping tiles after they are placed
     * 
     * @param tile the tile to check
     * @return a list with adjecent tiles
     */
    public Tile[] getAdjecentTiles(Tile tile) {
        Vector2 possition = tile.getPosition();
        Tile[][] board = null;
        return null;
    }
}
