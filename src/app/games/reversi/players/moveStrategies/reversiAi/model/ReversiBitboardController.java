package app.games.reversi.players.moveStrategies.reversiAi.model;

import app.games.framework.exceptions.InvalidMoveException;
import app.games.framework.game.mathComponents.Vector2;

/**
 * BitboardController
 *
 * Controls bitboards
 */
public class ReversiBitboardController {
    private final Vector2 dimensions = new Vector2(8, 8);
    private final Vector2[] dirs = {
        new Vector2(1, 0), new Vector2(-1, 0),
        new Vector2(0, 1), new Vector2(0, -1),
        new Vector2(1, 1), new Vector2(1, -1),
        new Vector2(-1, -1), new Vector2(-1, 1)
    };

    // Edge masks to prevent wrapping between H-file and A-file
    static final long NOT_LEFT_EDGE  = 0x7F7F7F7F7F7F7F7FL; // masks out x = 0
    static final long NOT_RIGHT_EDGE = 0xFEFEFEFEFEFEFEFEL; // masks out x = 7

    /**
     * Gets a string representation of the board
     *
     * @param board the board
     * @return a binary string
     */
    public String toString(long board) {
        int height = dimensions.y();
        int width = dimensions.x();

        String bits = String.format("%" + (width * height) + "s", Long.toBinaryString(board)).replace(' ', '0');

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
     * @param position the position a tile is placed at
     * @param board the existing bitboard
     * @return a new board with the tile placed
     */
    public long placeTile(Vector2 position, long board) {
        int x = dimensions.x() - position.x() - 1;
        int y = dimensions.y() - position.y() - 1;

        if (x < 0 || x >= dimensions.x() || y < 0 || y >= dimensions.y()) {
            throw new InvalidMoveException("position must be within the board");
        }

        board |= 1L << (y * dimensions.x() + x);

        return board;
    }

    /**
     * Gets the position of a single tile
     *
     * @param tile the board with 1 tile
     * @return the position as Vector2
     */
    public Vector2 getTilePosition(long tile) {
        if (tile == 0 || Long.bitCount(tile) != 1) {
            throw new IllegalArgumentException("tile must contain exactly one set bit");
        }

        int bitIndex = Long.numberOfTrailingZeros(tile);
        int bitX = bitIndex % dimensions.x();
        int bitY = bitIndex / dimensions.x();

        int x = dimensions.x() - bitX - 1;
        int y = dimensions.y() - bitY - 1;

        return new Vector2(x, y);
    }

    /**
     * Gets all opponent tiles flipped by placing a tile at position
     *
     * @param position the move position
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @return a bitboard of flipped tiles (0L if none)
     */
    public long getFLipped(Vector2 position, long playerBoard, long opponentBoard) {
        long moveTile = placeTile(position, 0L);

        // Cannot flip anything if the square is already occupied
        if (((playerBoard | opponentBoard) & moveTile) != 0L) {
            return 0L;
        }

        long flippedTiles = 0L;

        for (Vector2 dir : dirs) {
            int delta = dir.y() * dimensions.x() + dir.x();
            long neighbor = shift(moveTile, delta);

            flippedTiles |= validMovesRaycast(neighbor, delta, playerBoard, opponentBoard, 0L);
        }

        return flippedTiles;
    }

    /**
     * Gets valid moves
     *
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @return a board with all valid moves for the player set to 1
     */
    public long getMoves(long playerBoard, long opponentBoard) {
        long validTiles = 0L;
        long occupied = playerBoard | opponentBoard;

        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                long tile = 1L << (y * dimensions.x() + x);

                // Check if tile is empty
                if ((occupied & tile) == 0L) {
                    for (Vector2 dir : dirs) {
                        int delta = dir.y() * dimensions.x() + dir.x();
                        long neighbor = shift(tile, delta);

                        // Neighbor must belong to the opponent to start a valid ray
                        if ((opponentBoard & neighbor) != 0L) {
                            if (validMovesRaycast(neighbor, delta, playerBoard, opponentBoard, 0L) != 0L) {
                                validTiles |= tile;
                                break;
                            }
                        }
                    }
                }
            }
        }

        return validTiles;
    }

    /**
     * Shifts a bitboard by deltaDir while preventing horizontal wrap-around.
     * 
     * @param board the board to shift
     * @param deltaDir the direction
     * 
     * @return a shifted board
     */
    private long shift(long board, int deltaDir) {
        return switch (deltaDir) {
            case 1  -> (board >>> 1) & NOT_LEFT_EDGE;  // +x (right)
            case -1 -> (board << 1)  & NOT_RIGHT_EDGE; // -x (left)
            case 8  -> (board >>> 8);                  // +y (down)
            case -8 -> (board << 8);                   // -y (up)
            case 9  -> (board >>> 9) & NOT_LEFT_EDGE;  // +x, +y (down-right)
            case -9 -> (board << 9)  & NOT_RIGHT_EDGE; // -x, -y (up-left)
            case 7  -> (board >>> 7) & NOT_RIGHT_EDGE; // -x, +y (down-left)
            case -7 -> (board << 7)  & NOT_LEFT_EDGE;  // +x, -y (up-right)
            default -> 0L;
        };
    }

    /**
     * Does a recursive raycast starting from a specific position until it hits a player or an empty tile.
     *
     * @param tile the position to start from
     * @param deltaDir the direction the raycast travels in as int
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @param raycast the accumulated opponent tiles along the ray
     * @return a bitboard of captured tiles if it hits the player, otherwise 0L
     */
    private long validMovesRaycast(long tile, int deltaDir, long playerBoard, long opponentBoard, long raycast) {
        // border hit
        if (tile == 0L) {
            return 0L;
        }

        // player hit
        if ((tile & playerBoard) != 0L) {
            return raycast;
        }

        // empty tile hit
        if ((tile & opponentBoard) == 0L) {
            return 0L;
        }

        // opponent tile
        raycast |= tile;
        long nextTile = shift(tile, deltaDir);

        return validMovesRaycast(nextTile, deltaDir, playerBoard, opponentBoard, raycast);
    }
}
