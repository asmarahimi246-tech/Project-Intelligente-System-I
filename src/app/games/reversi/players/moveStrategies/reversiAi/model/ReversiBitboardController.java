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
        int height = dimensions.y();
        int width = dimensions.x();

        String bits = String.format("%" + (width * height) + "s",Long.toBinaryString(board)).replace(' ', '0');

        StringBuilder result = new StringBuilder();
        for (int row = 0; row < height; row++) {
            int start = row * width;
            result.append(bits, start, start + width);

            if (row < height - 1) {
                result.append('\n');
            }
        }

        return result.toString();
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

        int x = dimensions.x() - position.x() - 1;
        int y = dimensions.y() - position.y() - 1;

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
        // make board from move
        long tiles = 0x0000000000000000L;
        long tile= placeTile(position, tiles);

        for (Vector2 dir : dirs) {
            // get neighbor
            long neighbor;
            int delta = dir.y() * dimensions.x() + dir.x();
            if (delta >= 0) {
                neighbor = tile << delta;
            } else {
                neighbor = tile >>> -delta;
            }

            // get flipped tiles for this direction
            tiles |= validMovesRaycast(neighbor, dir, playerBoard, opponentBoard, 0x0000000000000000L);
        }
        return tiles;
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
                        } else if (validMovesRaycast(neighbor, dir, playerBoard, opponentBoard, 0x0000000000000000L) != 0) {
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
     * @param raycast the ray
     * 
     * @return a raycast to the player if it hit the player
     */
    private long validMovesRaycast(long tile, Vector2 direction, long playerBoard, long opponentBoard, long raycast) {        
        // base cases
        if ((tile & playerBoard) != 0) {
            // hit player tile
            return raycast;
        } else if ((tile & opponentBoard) == 0) {
            // hit empty tile
            return 0;
        }

        int square = Long.numberOfTrailingZeros(tile);
        int row = square / dimensions.y();
        int col = square % dimensions.x();

        int nextRow = row + direction.y();
        int nextCol = col + direction.x();

        if (nextRow < 0 || nextRow >= dimensions.y() || nextCol < 0 || nextCol >= dimensions.x()) {
            // ray reached the board edge
            return 0;
        }

        // add tile to ray
        raycast |= tile;

        // move in raycast direction
        int delta = direction.y() * dimensions.x() + direction.x();

        if (delta >= 0) {
            tile = tile << delta;
        } else {
            tile = tile >>> -delta;
        }

        // continue the raycast
        return validMovesRaycast(tile, direction, playerBoard, opponentBoard, raycast);
    }
}
