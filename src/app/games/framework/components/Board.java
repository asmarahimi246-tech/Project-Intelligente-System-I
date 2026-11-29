package app.games.framework.components;

import java.util.ArrayList;

import app.games.framework.exceptions.IlligalBoardStateException;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;

/**
 * Board
 */
public class Board {
    protected Tile[][] board = null;
    public Vector2 dimensions;
    protected Player emptyTile = null;

    /**
     * Creates a board an initializes the tiles
     * 
     * @param dimensions the dimensions of the board
     */
    public Board(Vector2 dimensions) {
        this.dimensions = dimensions;
        this.board = new Tile[dimensions.x()][dimensions.y()];

        // create tiles
        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                Vector2 position = new Vector2(x, y);
                board[x][y] = new Tile(position);
                int id = (x)*dimensions.x() + y + 1;
                board[x][y].setId(id);
            }
        }
    }

    /**
     * Checks if the board is full
     *
     * @return true if its full
     */
    public boolean isFull() {
        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                if (board[x][y].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets all tiles that a player can own
     * @param owner the player to check
     * @return a arraylist of tiles
     */
    public ArrayList<Tile> getValidTilesToPlaceOn (Player owner) {
        ArrayList<Tile> toReturn = new ArrayList<Tile>();
        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                if (board[x][y].isEmpty()) {
                    Vector2 position = new Vector2(x, y);
                    toReturn.add(getByPos(position));
                }
            }
        }
        return toReturn;
    }

    /**
     * Gets a tile by its ID
     *
     * @param id the id
     * @return the tile
     */
    public Tile getById(int id) {
        Tile toReturn = null;
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[x].length; y++) {
                if (board[x][y].getId() == id) {
                    toReturn = board[x][y];
                    break;
                }
            }
        }
        return toReturn;
    }

    /**
     * Gets a tile by its position
     *
     * @param possition the position
     * @return the tile
     */
    public Tile getByPos(Vector2 possition) {
        return (Tile) board[possition.x()][possition.y()];
    }

    /**
     * Creates a board from a other board
     *
     * @param other other
     * 
     * @thxs IlligalBoardStateException when the board to copy is null
     */
    public Board(Board other) throws IlligalBoardStateException {
        this.dimensions = other.getDimensions();
        this.board = new Tile[other.dimensions.x()][other.dimensions.y()];

        // and copy the owner
        for (int x = 0; x < dimensions.x(); x++) {
            for (int y = 0; y < dimensions.y(); y++) {
                Vector2 position = new Vector2(x, y);
                board[x][y] = new Tile(position);

                // set id
                int id = (x)*dimensions.x() + y + 1;
                board[x][y].setId(id);

                // set owner
                Player owner = other.board[x][y].getOwner();
                board[x][y].setOwner(owner);
            }
        }
    }

    /**
     * Gets the dimensions of the board
     * 
     * @return the dimensions in width and height
     */
    private Vector2 getDimensions() {
        return dimensions;
    }

    /**
     * Sets the starting pieces in the center of the board.
     *
     * @param player1 first player
     * @param player2 second player
     */
    public void setupStartingBoard(Player player1, Player player2) {
        board[3][3].setOwner(player2);
        board[4][4].setOwner(player2);
        board[3][4].setOwner(player1);
        board[4][3].setOwner(player1);
    }

    /**
     * Copys this board
     * @return the copy
     */
    public Board copy() {
        return new Board(this);
    }

    /**
     * Prints the board to the console for debugging.
     */
    public void debugPrint() {
        String toPrint = "";

        for (int x = 0; x < dimensions.x(); x++) {

            for (int y = 0; y < dimensions.y(); y++) {

                Player owner = board[x][y].getOwner();

                // add spacer
                if (y != 0) {
                    toPrint += "|";
                }

                if (owner == null) {
                    toPrint += "_";
                } else {
                    toPrint += owner.getName();
                }
            }
            toPrint += "\n";
        }
        System.out.println(toPrint);
    }
}

