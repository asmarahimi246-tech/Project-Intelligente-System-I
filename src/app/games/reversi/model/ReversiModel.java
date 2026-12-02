package app.games.reversi.model;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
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
    private ReversiBoard board = new ReversiBoard();
    private BiPredicate<Board, Vector2> isCurrentPlayer = (board, position) -> (!board.getByPos(position).isEmpty()) && (board.getByPos(position).getOwner() == currentPlayer);
    private final List<Player> players = new ArrayList<>();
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
        Vector2 position = move.position();

        int row = position.x();
        int col = position.y();

        if (!isValidMove(row, col)) {
            throw new InvalidMoveException("invalid move: " + row + "," + col);
        }

        List<int[]> capturedTiles = getCapturedTiles(row, col, currentPlayer);

        board.getByPos(position).setOwner(currentPlayer);

        for (int[] tile : capturedTiles) {
            board.getByPos(new Vector2(tile[0], tile[1])).setOwner(currentPlayer);
        }
    }

    /**
     * checks if a position is within the board
     * @param row
     * @param col
     * @return
     */
    private boolean isInsideBoard(int row, int col) {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    /**
     *
     * @param row
     * @param col
     * @return
     */
    public boolean isValidMove(int row, int col) {
        return isValidMove(row, col, currentPlayer);
    }

    /**
     * @param row
     * @param col
     * @param player
     * @return
     */
    private boolean isValidMove(int row, int col, Player player) {
        if (player == null || !isInsideBoard(row, col)) {
            return false;
        }

        if (!board.getByPos(new Vector2(row, col)).isEmpty()) {
            return false;
        }
        return !getCapturedTiles(row, col, player).isEmpty();
    }

    /**
     * @param row
     * @param col
     * @param player
     * @return
     */
    private List<int[]> getCapturedTiles(int row, int col, Player player) {
        List<int[]> captured = new ArrayList<>();

        for (int[] direction : DIRECTIONS) {
            int r = row + direction[0];
            int c = col + direction[1];

            List<int[]> line = new ArrayList<>();

            while (isInsideBoard(r, c) && !board.getByPos(new Vector2(r, c)).isEmpty()) {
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

    public int getScore(Player player) {
        int countScore = 0;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Tile tile = board.getByPos(new Vector2(row, col));

                if (!tile.isEmpty() && tile.getOwner() == player) {
                    countScore++;
                }
            }
        }
        return countScore;
    }

    /**
     * decides who the winner is
     * @return
     */
    public Player getWinner() {
        Player player1 = players.get(0);
        Player player2 = players.get(1);

        int score1 = getScore(player1);
        int score2 = getScore(player2);

        if (score1 > score2) {
            return player1;
        } else if (score2 > score1) {
            return player2;
        }

        return null;
    }

    public List<Vector2> getValidMoves(Player player) {
        List<Vector2> validMovesList = new ArrayList<>();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (isValidMove(row, col, player)) {
                    validMovesList.add(new Vector2(row, col));
                }
            }
        }
        return validMovesList;
    }

    /**
     * checks for valid moves for the player
     * @param player
     * @return
     */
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

    /**
     * checks if the game is over
     * @return
     */
    public boolean isGameOver() {
        if (players.size() < 2) {
            return false;
        }

        return !hasValidMoves(players.get(0)) && !hasValidMoves(players.get(1));
    }

    /**
     * sets the 4 starting stones in the middle of the board
     * @param player1
     * @param player2
     */
    public void initializeBoard(Player player1, Player player2) {
        board = new ReversiBoard();

        players.clear();
        players.add(player1);
        players.add(player2);

        board.getByPos(new Vector2(3, 4)).setOwner(player1);
        board.getByPos(new Vector2(4, 3)).setOwner(player1);
        board.getByPos(new Vector2(3, 3)).setOwner(player2);
        board.getByPos(new Vector2(4, 4)).setOwner(player2);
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
     * Sets the board
     *
     * @param toSet the board to set it to
     */
    public void setBoard(ReversiBoard toSet) {
        board = toSet;
    }
}
