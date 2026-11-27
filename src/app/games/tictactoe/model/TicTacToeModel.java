package app.games.tictactoe.model;

import java.util.function.BiPredicate;

import app.games.framework.components.Board;
import app.games.framework.exceptions.InvalidMoveException;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;
import app.util.Logger;

/**
 * <pre>
 * &gt; tictactoe rules &amp; game state
 *     &gt; board
 *     &gt; whose turn it is (X/O)
 *     &gt; if move is legal
 *     &gt; how moves change the board
 *     &gt; when win/loss/draw happens
 *     &gt; who won (X/O)
 *
 * &gt; must work separate from
 *     &gt; how board is displayed
 *     &gt; where input came from (terminal/gui/server)
 *     &gt; what type of player made the move (ai/human)
 *
 * EX:
 * &gt; bool: isValidMove()
 * &gt; SwitchTurn() --&gt; change per move whose turn it is
 * &gt; bool: isGameOVer()
 * &gt; GameResult: getResult()
 * </pre>
 */
public class TicTacToeModel {
    private Player currentPlayer;
    private Board board = new TicTacToeBoard();
    private BiPredicate<Board, Vector2> isCurrentPlayer = (board, position) -> (!board.getByPos(position).isEmpty()) && (board.getByPos(position).getOwner() == currentPlayer);

    /**
     * Gets the board
     * 
     * @return the board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Places a move
     * 
     * @param move the move to place
     * @throws InvalidMoveException when the move is invalid
     */
    public void placeMove(TicTacToeMove move) throws InvalidMoveException {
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
    public boolean checkForWin() {
        // checks cols
        for (int row = 0; row < 3; row++) {
            // check for player
            if (isCurrentPlayer.test(board, new Vector2(row, 0)) && isCurrentPlayer.test(board, new Vector2(row, 1)) && isCurrentPlayer.test(board, new Vector2(row, 2))) {
                return true;
            }
        }

        // checks rows
        for (int col = 0; col < 3; col++) {
            // check for player
            if (isCurrentPlayer.test(board, new Vector2(0, col)) && isCurrentPlayer.test(board, new Vector2(1, col)) && isCurrentPlayer.test(board, new Vector2(2, col))) {
                return true;
            }
        }

        // checks diagonal top left to bottom right
        // check for player
        if (isCurrentPlayer.test(board, new Vector2(0, 0)) && isCurrentPlayer.test(board, new Vector2(1, 1)) && isCurrentPlayer.test(board, new Vector2(2, 2))) {
            return true;
        }

        // checks diagonal top right to bottom left
        // check for player
        if (isCurrentPlayer.test(board, new Vector2(2, 0)) && isCurrentPlayer.test(board, new Vector2(1, 1)) && isCurrentPlayer.test(board, new Vector2(0, 2))) {
            return true;
        }

        // no one can win
        return false;
    }

    /**
     * Sets the board
     * 
     * @param toSet the board to set it to
     */
    public void setBoard(Board toSet) {
        board = toSet;
    }
}
