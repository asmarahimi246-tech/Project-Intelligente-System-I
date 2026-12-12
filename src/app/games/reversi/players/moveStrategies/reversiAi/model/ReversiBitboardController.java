package app.games.reversi.players.moveStrategies.reversiAi.model;

import app.games.framework.exceptions.InvalidMoveException;
import app.games.framework.game.mathComponents.Vector2;

/**
 * BitboardController
 *
 * Controls bitboards
 * 
 * NOTE: it uses MSB first
 * 
 * AI usage:
 * Ai used for generating shifts and masks
 * 
 * TODO: optimization explenations and sources
 */
public class ReversiBitboardController {
    private final Vector2 dimensions = new Vector2(8, 8);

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
     * Gets valid moves
     *
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @return a board with all valid moves for the playerset to 1
     */
    public long getMoves(long playerBoard, long opponentBoard) {
        long empty = ~(playerBoard | opponentBoard);
        long maskL = opponentBoard & NOT_LEFT_EDGE;
        long maskR = opponentBoard & NOT_RIGHT_EDGE;

        long moves = ((rayRight(playerBoard, maskL, 1) >>> 1) & NOT_LEFT_EDGE)
                   | ((rayLeft(playerBoard, maskR, 1) << 1)  & NOT_RIGHT_EDGE)
                   | (rayRight(playerBoard, opponentBoard, 8) >>> 8)
                   | (rayLeft(playerBoard, opponentBoard, 8) << 8)
                   | ((rayRight(playerBoard, maskL, 9) >>> 9) & NOT_LEFT_EDGE)
                   | ((rayLeft(playerBoard, maskR, 9) << 9)  & NOT_RIGHT_EDGE)
                   | ((rayRight(playerBoard, maskR, 7) >>> 7) & NOT_RIGHT_EDGE)
                   | ((rayLeft(playerBoard, maskL, 7) << 7)  & NOT_LEFT_EDGE);

        return moves & empty;
    }

    /**
     * Computes all flipped discs for a move across all 8 directions
     * 
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @param move the move as a bit
     * 
     * @return a board with all valid moves for the playerset to 1
     */
    public long getFlipped(long move, long playerBoard, long opponentBoard) {
        long maskL = opponentBoard & NOT_LEFT_EDGE;
        long maskR = opponentBoard & NOT_RIGHT_EDGE;

        long r1 = rayRight(move, maskL, 1);
        long l1 = rayLeft(move, maskR, 1);
        long r8 = rayRight(move, opponentBoard, 8);
        long l8 = rayLeft(move, opponentBoard, 8);
        long r9 = rayRight(move, maskL, 9);
        long l9 = rayLeft(move, maskR, 9);
        long r7 = rayRight(move, maskR, 7);
        long l7 = rayLeft(move, maskL, 7);

        long flips = 0L;
        if (((r1 >>> 1) & playerBoard) != 0L) flips |= r1;
        if (((l1 << 1)  & playerBoard) != 0L) flips |= l1;
        if (((r8 >>> 8) & playerBoard) != 0L) flips |= r8;
        if (((l8 << 8)  & playerBoard) != 0L) flips |= l8;
        if (((r9 >>> 9) & playerBoard) != 0L) flips |= r9;
        if (((l9 << 9)  & playerBoard) != 0L) flips |= l9;
        if (((r7 >>> 7) & playerBoard) != 0L) flips |= r7;
        if (((l7 << 7)  & playerBoard) != 0L) flips |= l7;

        return flips;
    }

    /**
     * Right raycast with 3 rays
     *
     * @param start start
     * @param mask mask
     * @param shift shift
     * 
     * @return ray
     */
    private long rayRight(long start, long mask, int shift) {
        long ray = (start >>> shift) & mask;
        ray |= (ray >>> shift) & mask;
        long mask2 = mask & (mask >>> shift);
        ray |= (ray >>> (shift << 1)) & mask2;
        ray |= (ray >>> (shift << 1)) & mask2;
        return ray;
    }

    /**
     * Left raycast with 3 rays
     *
     * @param start start
     * @param mask mask
     * @param shift shift
     * 
     * @return ray
     */
    private long rayLeft(long start, long mask, int shift) {
        long ray = (start << shift) & mask;
        ray |= (ray << shift) & mask;
        long mask2 = mask & (mask << shift);
        ray |= (ray << (shift << 1)) & mask2;
        ray |= (ray << (shift << 1)) & mask2;
        return ray;
    }
}
