package games.reversi;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.Predicate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.games.framework.components.BitboardFactory;
import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.game.mathComponents.Vector2;
import app.games.reversi.ReversiPage;
import app.games.reversi.model.ReversiBoard;
import app.games.reversi.players.LocalPlayer;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiBitboardController;
import app.util.Logger;

class BitBoardTest {
    private final LocalPlayer currentPlayer = new LocalPlayer(null);
    private final LocalPlayer opponent = new LocalPlayer(null);
    private ReversiBoard board;
    private final ReversiBitboardController controller = new ReversiBitboardController();
    private long currentPlayerBoard;
    private long opponenentBoard;

    /**
     * Makes the board
     */
    @BeforeEach
    void makeBoard() {
        board = new ReversiBoard();
        board.getByPos(new Vector2(3, 3)).setOwner(currentPlayer);
        board.getByPos(new Vector2(4, 4)).setOwner(currentPlayer);

        // get the tiles of the currentPlayer using a predicate
        Predicate<Tile> currentPlayerPredicate = (Tile tile) -> {
            if (tile.getOwner() == currentPlayer ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory currentPlayerBoardFactory = new BitboardFactory(board, currentPlayerPredicate);
        currentPlayerBoard = currentPlayerBoardFactory.getBoard();

        board.getByPos(new Vector2(3, 4)).setOwner(opponent);
        board.getByPos(new Vector2(4, 3)).setOwner(opponent);

        // get the tiles of the opponent using a predicate
        Predicate<Tile> opponentPredicate = (Tile tile) -> {
            if (tile.getOwner() == opponent ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory opponentBoardFactory = new BitboardFactory(board, opponentPredicate);
        opponenentBoard = opponentBoardFactory.getBoard();
    }

    /**
     * Test starting moves for player
     */
    @Test
    void playerStartingMoves() {
        long validMoves = controller.getMoves(currentPlayerBoard, opponenentBoard);

        ReversiBoard validMovesBoard = new ReversiBoard();
        validMovesBoard.getByPos(new Vector2(2, 4)).setOwner(currentPlayer);
        validMovesBoard.getByPos(new Vector2(3, 5)).setOwner(currentPlayer);
        validMovesBoard.getByPos(new Vector2(4, 2)).setOwner(currentPlayer);
        validMovesBoard.getByPos(new Vector2(5, 3)).setOwner(currentPlayer);

        // get the tiles of the currentPlayer using a predicate
        Predicate<Tile> currentPlayerPredicate = (Tile tile) -> {
            if (tile.getOwner() == currentPlayer ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory currentPlayerBoardFactory = new BitboardFactory(validMovesBoard, currentPlayerPredicate);
        long validMovesBitBoard = currentPlayerBoardFactory.getBoard();

        String validMovesControlString = controller.toString(validMovesBitBoard);
        String validMovesString = controller.toString(validMoves);
        String playerString = controller.toString(currentPlayerBoard);

        Logger.logErr(validMovesControlString + "\n");
        Logger.logErr(validMovesString + "\n");
        Logger.logErr(playerString + "\n");

        assertEquals(validMovesBitBoard, validMoves);
    }

    /**
     * Test placing of tiles
     */
    @Test
    void tilesPlace() {
        Vector2 possition = new Vector2(1, 2);
        long placed = controller.placeTile(possition , currentPlayerBoard);

        Board validPlaced = board.copy();
        validPlaced.getByPos(possition).setOwner(currentPlayer);

        // get the tiles of the currentPlayer using a predicate
        Predicate<Tile> currentPlayerPredicate = (Tile tile) -> {
            if (tile.getOwner() == currentPlayer ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory currentPlayerBoardFactory = new BitboardFactory(validPlaced, currentPlayerPredicate);
        long validPlacedBitBoard = currentPlayerBoardFactory.getBoard();

        String validPlacedControlString = controller.toString(validPlacedBitBoard);
        String validPlacedString = controller.toString(placed);

        Logger.logErr(validPlacedControlString + "\n");
        Logger.logErr(validPlacedString + "\n");

        assertEquals(validPlacedString, validPlacedControlString);
    }

    /**
     * Test flipping of tiles
     */
    @Test
    void tilesFlipped() {
        Vector2 possition = new Vector2(4,2);

        long flipped = controller.getFLipped(possition, currentPlayerBoard, opponenentBoard);

        ReversiBoard validFlipped = new ReversiBoard();
        validFlipped.getByPos(new Vector2(4, 3)).setOwner(currentPlayer);

        // get the tiles of the currentPlayer using a predicate
        Predicate<Tile> currentPlayerPredicate = (Tile tile) -> {
            if (tile.getOwner() == currentPlayer ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory currentPlayerBoardFactory = new BitboardFactory(validFlipped, currentPlayerPredicate);
        long validFlippedBitBoard = currentPlayerBoardFactory.getBoard();

        String validFlippedControlString = controller.toString(validFlippedBitBoard);
        String validFlippedString = controller.toString(flipped);

        Logger.logErr(validFlippedControlString + "\n");
        Logger.logErr(validFlippedString + "\n");

        assertEquals(validFlippedControlString, validFlippedString);
    }
}