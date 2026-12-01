package app.games.reversi.model;

import app.games.framework.components.Board;
import app.games.framework.exceptions.InvalidMoveException;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;
import app.util.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

/**
 *
 */
public class ReversiModel {
    private Player currentPlayer;
    Board board = new Board(new Vector2(8, 8));   private final List<Player> players = new ArrayList<>();
    private BiPredicate<Board, Vector2> isCurrentPlayer = (board, position) -> (!board.getByPos(position).isEmpty()) && (board.getByPos(position).getOwner() == currentPlayer);

    // Alle acht mogelijke richtingen
    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    /**
     * Gets the board
     *
     * @return the board
     */
    public Board getBoard() {
        return board;
    }
    // Controleert of een positie binnen het bord valt
    private boolean isInsideBoard(int row, int col) {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    // Controleert of de speler een geldige zet kan doen
    public boolean isValidMove(int row, int col) {
        return isValidMove(row, col, currentPlayer);
    }

    private boolean isValidMove(int row, int col, Player player) {
        if (player == null || !isInsideBoard(row, col)) {
            return false;
        }

        if (!board.getByPos(new Vector2(row, col)).isEmpty()) {
            return false;
        }

        return !getCapturedTiles(row, col, player).isEmpty();
    }

    // Zoekt alle stenen die door een zet worden ingesloten
    private List<int[]> getCapturedTiles(int row, int col, Player player) {
        List<int[]> captured = new ArrayList<>();

        for (int[] direction : DIRECTIONS) {
            int r = row + direction[0];
            int c = col + direction[1];

            List<int[]> line = new ArrayList<>();

            while (isInsideBoard(r, c)
                    && !board.getByPos(new Vector2(r, c)).isEmpty()) {

                Player owner = board.getByPos(new Vector2(r, c)).getOwner();

                if (owner == player) {
                    if (!line.isEmpty()) {
                        captured.addAll(line);
                    }
                    break;
                }

                line.add(new int[]{r, c});

                r += direction[0];
                c += direction[1];
            }
        }

        return captured;
    }

    /**
     * Places a move
     *
     * @param move the move to place
     * @throws InvalidMoveException when the move is invalid
     */
    public void placeMove(ReversiMove move) throws InvalidMoveException {
        Vector2 position = move.position();

        if (board.getByPos(position).isEmpty()) {
            board.getByPos(position).setOwner(currentPlayer);
        } else {
            throw new InvalidMoveException("invalid move (tile not empty): " + position);
        }
    }

    // Controleert of een speler nog geldige zetten heeft
    public boolean hasValidMoves(Player player) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (isValidMove(row, col, player)) {
                    return true;
                }
            }
        }

        return false;
    }

    // Controleert of het spel afgelopen is
    public boolean isGameOver() {
        if (players.size() < 2) {
            return false;
        }

        return !hasValidMoves(players.get(0))
                && !hasValidMoves(players.get(1));
    }


    // Initialiseert de vier middelste stenen
    public void initializeBoard(Player firstPlayer, Player secondPlayer) {
        board = new Board(new Vector2(8, 8));

        board.getByPos(new Vector2(3, 3)).setOwner(secondPlayer);
        board.getByPos(new Vector2(4, 4)).setOwner(secondPlayer);
        board.getByPos(new Vector2(3, 4)).setOwner(firstPlayer);
        board.getByPos(new Vector2(4, 3)).setOwner(firstPlayer);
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
    public void setBoard(Board toSet) {
        board = toSet;
    }
}
