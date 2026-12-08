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
     * 
     * @param position the position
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
}
