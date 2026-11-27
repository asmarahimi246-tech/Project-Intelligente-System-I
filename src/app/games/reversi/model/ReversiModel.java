package app.games.reversi.model;

import app.games.framework.components.Board;
import app.games.framework.exceptions.InvalidMoveException;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;
import app.util.Logger;
import java.util.function.BiPredicate;

/**
 *
 */
public class ReversiModel {
    private Player currentPlayer;
    private ReversiBoard board = new ReversiBoard();
    private BiPredicate<Board, Vector2> isCurrentPlayer = (board, position) -> (!board.getByPos(position).isEmpty()) && (board.getByPos(position).getOwner() == currentPlayer);

    /**
     * Gets the board
     *
     * @return the board
     */
    public ReversiBoard getBoard() {
        return board;
    }

    /**
     * Places a move
     *
     * @param move the move to place
     * @throws InvalidMoveException when the move is invalid
     */
    public void placeMove(ReversiMove move) throws InvalidMoveException {
        if (board.getByPos(move.position()).isEmpty()) {
            board.getByPos(move.position()).setOwner(currentPlayer);
        } else {
            throw new InvalidMoveException("invalid move (tile not empty): " + move.position().x() + "," + move.position().y());
        }
    }

    /**
     * Gets the player whos turn it is
     *
     * @return the player
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Sets the player whos turn it is
     *
     * @param currentPlayer the current player
     */
    public void setCurrentPlayer(Player currentPlayer) {
        Logger.logDebug("current player = " + currentPlayer.getName());
        this.currentPlayer = currentPlayer;
    }

    /**
     * Checks if the current player wins
     *
     * @return true if the player wins
     */
//    public boolean checkForWin() {
//    }

    /**
     * Sets the board
     *
     * @param toSet the board to set it to
     */
    public void setBoard(ReversiBoard toSet) {
        board = toSet;
    }
}
