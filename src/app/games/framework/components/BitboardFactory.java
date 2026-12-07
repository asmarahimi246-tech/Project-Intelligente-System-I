package app.games.framework.components;

import java.util.function.Predicate;

import app.games.framework.exceptions.IlligalBoardStateException;
import app.games.framework.game.mathComponents.Vector2;

/**
 * Bitboard
 * 
 * Sources:
 * Bitboard: https://www.youtube.com/watch?v=MzfQ8H16n0M
 */
public class BitboardFactory {
    private Vector2 dimensions;
    /** standard starting position */
    long tiles = 0x0000000000000000L;

    /**
     * Makes a bitboard from normal board based on a condition
     * 
     * @param board the board to read
     * @param whenOne the condition
     */
    public BitboardFactory(Board board, Predicate<Tile> whenOne) {
        dimensions = board.dimensions;

        if (dimensions.x() > 8 || dimensions.y() > 8) {
            throw new IlligalBoardStateException("board to big");
        }

        // copy the other board
        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                // get tile
                Vector2 position = new Vector2(x, y);
                Tile tile = board.getByPos(position);

                // check if it passes the perdicate
                if (whenOne.test(tile)) {
                    placeTile(position);
                }
            }
        }
    }

    /**
     * Places a tile at the position
     * 
     * @param position the position
     */
    private void placeTile(Vector2 position) {
        int x = (int) position.x();
        int y = (int) position.y();

        if (x < 0 || x >= dimensions.x() || y < 0 || y >= dimensions.y()) {
            throw new IlligalBoardStateException("position must be within the board");
        }

        tiles |= 1L << (y*dimensions.x() + x);
    }
    
    /**
     * Gets the board
     * 
     * @return the board
     */
    public long getBoard() {
        return tiles;
    }
}