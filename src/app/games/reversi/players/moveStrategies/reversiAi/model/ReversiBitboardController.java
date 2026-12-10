package app.games.reversi.players.moveStrategies.reversiAi.model;

import app.games.framework.exceptions.IlligalBoardStateException;
import app.games.framework.game.mathComponents.Vector2;

/**
 * BitboardController
 * 
 * Controls bitboards
 */
public class ReversiBitboardController {
    private final Vector2 dimensions = new Vector2(8, 8);
    private final Vector2[] dirs = {new Vector2(1, 0),new Vector2(-1, 0),new Vector2(0, 1),new Vector2(0, -1),new Vector2(1, 1),new Vector2(1, -1),new Vector2(-1, -1),new Vector2(-1, 1)};

    // edge masks to prevent wrapping between H-file and A-file
    // used for diagonal checks
    static final long NOT_A_FILE = 0xFEFEFEFEFEFEFEFEL;
    static final long NOT_H_FILE = 0x7F7F7F7F7F7F7F7FL;

    /**
     * Gets a strig of the board
     * 
     * @param board the board
     * 
     * @return a binary string
     */
    public String toString(long board) {
        return String.format("%64s", Long.toBinaryString(board)).replace(' ', '0');
    }
    
    /**
     * Places a tile at the position
     * 
     * TODO: tile flipping
     * @param position the position a tile is placed at
     * @param board
     * 
     * @return returns a new board with the tile placed
     */
    public long placeTile(Vector2 position, long board) {

        int x = (int) position.x();
        int y = (int) position.y();

        if (x < 0 || x >= dimensions.x() || y < 0 || y >= dimensions.y()) {
            throw new IlligalBoardStateException("position must be within the board");
        }

        board |= 1L << (y*dimensions.x() + x);

        return board;
    }

    /**
     * Get flipped tiles
     * TODO:
     * 
     * @param position the position
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * 
     * @return 0
     */
    public long getFLipped (Vector2 position, long playerBoard, long opponentBoard) {
        // 0 0 0 0 
        // 0 0 0 0
        // 0 0 1 0
        // 0 0 0 0
        //
        // make board from move
        long tiles = 0x0000000000000000L;
        long possitionBoard = placeTile(position, tiles);

        //for (Vector2 dir : dirs) {
        //    while (!())
        //}
        throw new UnsupportedOperationException("Unimplemented method 'getFliped'");
    }
    
    /**
     * Gets valid moves
     * 
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * 
     * @return a board with all valid moves for the player being 1
     */
    public long getMoves(long playerBoard, long opponentBoard) {
        long validTiles = 0x0000000000000000L;

        // loop through possitions
        for (int x = 0; x < dimensions.x(); x++) {
           for (int y = 0; y < dimensions.y(); y++) {
                // make board for every move
                long tile = 1L << (y*dimensions.x() + x);

                 // check if tile is empty
                if (((playerBoard | opponentBoard) & tile) == 0) {

                    // directions
                    for (Vector2 dir : dirs) {

                        // get neighbor
                        long neighbor;

                        int delta = dir.y() * 8 + dir.x();
                        if (delta >= 0) {
                            neighbor = tile << delta;
                        } else {
                            neighbor = tile >>> -delta;
                        }

                        // if neighbor is self
                        if ((playerBoard & neighbor) != 0) {
                            continue;

                        // if neighbor is empty
                        } else if (((playerBoard | opponentBoard) & neighbor) == 0) {
                            continue;

                        // do raycast
                        } else if (validMovesRaycast(neighbor, dir, playerBoard, opponentBoard)) {
                            validTiles |= tile;
                            // only one valid move is needed
                            break;
                        }
                    }
                }
            } 
        }

        return validTiles;
    }

    /**
     * Does a recursive raycast starting from a specific position until it hits a player or an empty tile
     * 
     * @param tile the position to start from
     * @param direction the direction the raycast travels in
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * 
     * @return the true if the starting possition is valid
     */
    private boolean validMovesRaycast(long tile, Vector2 direction, long playerBoard, long opponentBoard) {        
        // base cases
        if ((tile & playerBoard) != 0) {
            // hit player tile
            return true;
        } else if ((tile & opponentBoard) == 0) {
            // hit empty tile
            return false;
        }

        int delta = direction.y() * 8 + direction.x();

        // move in raycast direction
        if (delta >= 0) {
            tile = tile << delta;
        } else {
            tile = tile >>> -delta;
        }

        // continue the raycast
        return validMovesRaycast(tile, direction, playerBoard, opponentBoard);
    }
}
