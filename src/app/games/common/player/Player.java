package app.games.common.player;

import app.games.common.move.Move;
// TODO: provide moves
/**
 * A Player
 */
public interface Player {

    String playerName = null;

    /**
     * Gets the name of a player
     * 
     * @return the name
     */
    String getName();

    /**
     * Gets the move
     * 
     * @return the move
     */
    Move getMove();

    /**
     * Sets the name of a player
     */
    void setName();

}