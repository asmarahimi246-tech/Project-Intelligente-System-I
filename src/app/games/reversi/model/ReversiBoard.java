package app.games.reversi.model;

import java.util.ArrayList;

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
        ArrayList<Tile> toReturn = new ArrayList<>();

        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                Vector2 possition = new Vector2(x, y);
                Tile tile = getByPos(possition);

                // check if the tile is empty
                if (tile.isEmpty()) {

                    // get neighbors
                    ArrayList<Tile> neighbors = getAdjecentTiles(tile);
                    for (Tile neighbor : neighbors) {

                        // neighbor is self
                        if (neighbor.getOwner() == owner) {
                            continue;

                        // neighbor is empty
                        } else if (neighbor.isEmpty()) {
                            continue;

                        // do raycast
                        } else {
                            Vector2 direction = neighbor.position.subtract(possition);
                            Tile hit = raycast(possition, direction, new Player[] {owner, emptyTile});

                            // self found with only opponent tiles in between
                            if (hit.getOwner() == owner) {
                                toReturn.add(tile);
                            }
                        }
                    }
                }
            }
        }
        return toReturn;
    }

    /**
     * Does a recursive raycast starting from a specific position until it hits a player or an empty tile
     * 
     * @param position the position to start from
     * @param direction the direction the raycast travels in
     * @param targets the targets that the raycast can hit
     * 
     * @return the tile it hit
     */
    private Tile raycast(Vector2 position, Vector2 direction, Player[] targets) {
        Tile toReturn = null;
        // base cases
        // TODO: hit target

        // TODO: next hit is board edge

        // TODO: the raycast
        return toReturn;
    }
    
    /**
     * Gets all the tiles that are adjecent to a specific tile
     * 
     * Usefull for flipping tiles after they are placed
     * 
     * @param tile the tile to check
     * @return a list with adjecent tiles
     */
    public ArrayList<Tile> getAdjecentTiles(Tile tile) {
        Vector2 possition = tile.getPosition();

        // get bounds
        int minX = possition.x() - 1;
        int maxX = possition.x() + 1;

        int minY = possition.y() - 1;
        int maxY = possition.y() + 1;

        if (possition.x() == 0) {
            minX = possition.x();
        } else if (possition.x() == dimensions.x()) {
            maxX = possition.x();
        }

        if (possition.y() == 0) {
            minY = possition.y();
        } else if (possition.y() == dimensions.y()) {
            maxY = possition.y();
        }

        // get tiles
        ArrayList<Tile>  adjacent = new ArrayList<>();

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                if (x != 0 || y != 0) {
                    Vector2 possition2 = new Vector2(x, y);
                    adjacent.add(getByPos(possition2));
                }
            }
        }

        return adjacent;
    }
}
