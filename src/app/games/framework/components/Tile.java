package app.games.framework.components;

import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;

/**
 * TIle
 */
public class Tile {
    /** The owner of the tile */
    public Player owner = null;
    /** The tile ID */
    public int id;
    /** The position of the tile */
    public Vector2 position;

    /**
     * Makes a tile at the possition
     * 
     * @param position the position of the tile
     */
    public Tile(Vector2 position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "" + id;
    }

    /**
     * Sets the owner
     * @param owner owner
     */
    public void setOwner(Player owner) {
        this.owner = owner;
    }

    /**
     * Gets the owner
     * 
     * @return the owner
     */
    public Player getOwner() {
        return owner;
    }

    /**
     * Sets the id
     * @param id owner
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the ID
     * 
     * @return the ID
     */
    public int getId() {
        return id;
    }

    /**
     * Checks if the tile is empty
     * 
     * @return true if empty
     */
    public boolean isEmpty() {
        if (owner == null) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Gets the position of the tile
     * 
     * @return the position 
     */
    public Vector2 getPosition() {
        return position;
    }
}
