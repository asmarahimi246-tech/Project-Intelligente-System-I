package games.reversi;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.games.framework.components.BitboardFactory;
import app.games.framework.components.Tile;
import app.games.framework.game.mathComponents.Vector2;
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
        System.out.println(currentPlayer.getName());
        String binary = controller.toString(currentPlayerBoard);

        System.out.println(opponent.getName());
        binary = controller.toString(opponenentBoard);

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

        Logger.logErr(validMovesControlString);
        Logger.logErr(validMovesString);


        assertEquals(validMovesBitBoard, validMoves);
    }
}