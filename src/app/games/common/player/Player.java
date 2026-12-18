package app.games.common.player;

import app.games.common.move.Move;
// TODO: provide moves
/**
 * A Player
 */
public interface Player {

    public String PLAYER_NAME = null;

    /**
     * Gets the name of a player
     * 
     * @return the name
     */
    public String getName();

    /**
     * Gets the move
     * 
     * @return the move
     */
    public Move getMove();

    /**
     * Sets the name of a player
     */
    public void setName();

}