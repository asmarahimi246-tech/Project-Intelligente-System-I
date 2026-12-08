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

    // edge masks to prevent wrapping between H-file and A-file
    // used for diagonal checks
    static final long NOT_A_FILE = 0xFEFEFEFEFEFEFEFEL;
    static final long NOT_H_FILE = 0x7F7F7F7F7F7F7F7FL;
    
    /**
     * Places a tile at the position
     * 
     * TODO: tile flipping
     * @param position the position a tile is placed at
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * 
     * @return returns a new board with the tile placed
     */
    public long placeTile(Vector2 position, long playerBoard, long opponentBoard) {

        int x = (int) position.x();
        int y = (int) position.y();

        if (x < 0 || x >= dimensions.x() || y < 0 || y >= dimensions.y()) {
            throw new IlligalBoardStateException("position must be within the board");
        }

        playerBoard |= 1L << (y*dimensions.x() + x);

        return playerBoard;
    }

    /**
     * Get flipped tiles
     * TODO:
     * 
     * @return 0
     */
    public long getFLipped () {
        return 0;
    }
    
    /**
     * Gets valid moves
     * 
     * @param playerBoard the board of the player
     * @param opponentBoard the board of the opponent
     * @return a board with all valid moves for the player being 1
     */
    public long getMoves(long playerBoard, long opponentBoard) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMoves'");
    }
}
