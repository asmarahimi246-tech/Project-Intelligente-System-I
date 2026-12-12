package games.reversi;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

import app.games.framework.components.BitboardFactory;
import app.games.framework.components.Tile;
import app.games.framework.game.mathComponents.Vector2;
import app.games.reversi.model.ReversiBoard;
import app.games.reversi.players.LocalPlayer;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiBitboardController;

class BitBoardTest {
    private final LocalPlayer currentPlayer = new LocalPlayer(null);
    private final ReversiBitboardController controller = new ReversiBitboardController();
    private long currentPlayerBoard;

    /**
     * Helper makes a board from a string
     * 
     * @param marker the marker to check for
     * @param rows the strings
     * @return a bitboard
     */
    private long bitboardFrom(String marker, String... rows) {
        long board = 0L;
        char symbol = marker.charAt(0);

        for (int y = 0; y < rows.length; y++) {
            for (int x = 0; x < rows[y].length(); x++) {
                if (rows[y].charAt(x) == symbol) {
                    int index = 63 - (y * 8 + x);
                    board |= (1L << index);
                }
            }
        }

        return board;
    }

    /**
     * Helper to make errors readable
     * 
     * @param bits bits
     * @return a string
     */
    private String boardString(long bits) {
        StringBuilder result = new StringBuilder();

        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                // MSB
                int index = 63 - (y * 8 + x);
                result.append((bits & (1L << index)) != 0 ? '*' : '.');
            }
            result.append('\n');
        }

        return result.toString();
    }


    /**
     * Test placing of tiles
     */
    @Test
    void tilePlaceEqualToNonBitboard() {
        Vector2 possition = new Vector2(1, 2);

        long placed = controller.placeTile(possition , currentPlayerBoard);

        ReversiBoard board = new ReversiBoard();
        board.getByPos(possition).setOwner(currentPlayer);

        // get the tiles of the currentPlayer using a predicate
        Predicate<Tile> currentPlayerPredicate = (Tile tile) -> {
            if (tile.getOwner() == currentPlayer ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory currentPlayerBoardFactory = new BitboardFactory(board, currentPlayerPredicate);
        long expectedPlaced = currentPlayerBoardFactory.getBoard();

        assertEquals(expectedPlaced, placed);
    }

    /**
     * Test placing of tiles
     */
    @Test
    void tilePlace() {
        // Move at (1, 5). The O tiles are bounded by X at (4, 2).
        String[] position = {
            "........",
            "........",
            "....X...",
            "........",
            "........",
            ".*......",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);

        // Both diagonal opponent tiles should be flipped.
        long expected = bitboardFrom("*",
            "........",
            "........",
            "....*...",
            "........",
            "........", 
            ".*......",
            "........",
            "........"
        );

        long actual = controller.placeTile(new Vector2(1, 5), player);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test starting moves for player
     */
    @Test
    void playerStartingMoves() {
        String[] position = {
            "........",
            "........",
            "....*...",
            "...XO*..",
            "..*OX...",
            "...*....",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);
        long expected = bitboardFrom("*", position);
        long actual = controller.getMoves(player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that multiple opponent tiles are flipped horizontally
     * when bounded by one of the player's tiles.
     */
    @Test
    void flipsMultipleOpponentsHorizontally() {
        // Move at (1, 3). The two O tiles are bounded by X at (4, 3).
        String[] position = {
            "........",
            "........",
            "........",
            ".*OOX...",
            "........",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);

        // Both opponent tiles should be flipped.
        long expected = bitboardFrom("*",
            "........",
            "........",
            "........",
            "..**....",
            "........",
            "........",
            "........",
            "........"
        );

        long move = controller.placeTile(new Vector2(1, 3), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that an opponent tile is flipped diagonally down and to the right.
     */
    @Test
    void flipsOneOpponentDiagonallyDownRight() {
        // Move at (2, 2), opponent at (3, 3), and player tile at (4, 4).
        String[] position = {
            "........",
            "........",
            "..*.....",
            "...O....",
            "....X...",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);

        // Only the opponent tile at (3, 3) should be flipped.
        long expected = bitboardFrom("*",
            "........",
            "........",
            "........",
            "...*....",
            "........",
            "........",
            "........",
            "........"
        );

        long move = controller.placeTile(new Vector2(2, 2), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that multiple opponent tiles are flipped diagonally up and to the right.
     */
    @Test
    void flipsMultipleOpponentsDiagonallyUpRight() {
        // Move at (1, 5). The O tiles are bounded by X at (4, 2).
        String[] position = {
            "........",
            "........",
            "....X...",
            "...O....",
            "..O.....",
            ".*......",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);

        // Both diagonal opponent tiles should be flipped.
        long expected = bitboardFrom("*",
            "........",
            "........",
            "........",
            "...*....",
            "..*.....",
            "........",
            "........",
            "........"
        );

        long move = controller.placeTile(new Vector2(1, 5), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that no opponent tile is flipped when the line is not bounded
     * by a player tile.
     */
    @Test
    void doesNotFlipUnboundedOpponentTiles() {
        // The O tiles to the right of the move have no X tile beyond them.
        String[] position = {
            "........",
            "........",
            "........",
            ".*OO....",
            "........",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);
        long expected = 0L;
        long move = controller.placeTile(new Vector2(1, 3), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that a move does not flip opponent tiles when the next square
     * in that direction is empty.
     */
    @Test
    void doesNotFlipWhenAdjacentSquareIsEmpty() {
        // There is an empty square between the move and the opponent tile.
        String[] position = {
            "........",
            "........",
            "........",
            ".*.OX...",
            "........",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);
        long expected = 0L;
        long move = controller.placeTile(new Vector2(1, 3), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that a move does not wrap around the right edge of the board.
     */
    @Test
    void doesNotFlipAcrossBoardEdge() {
        // The O tiles are on the other side of the row from the move.
        // They must not be treated as adjacent through the board edge.
        String[] position = {
            "........",
            "........",
            "........",
            "O......*",
            "........",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);
        long expected = 0L;
        long move = controller.placeTile(new Vector2(7, 3), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }

    /**
     * Test that an opponent tile is not flipped if the move is not
     * followed by an opponent tile in that direction.
     */
    @Test
    void doesNotFlipPlayerTile() {
        // The adjacent tile is already the player's tile, not an opponent's.
        String[] position = {
            "........",
            "........",
            "........",
            ".*X.....",
            "........",
            "........",
            "........",
            "........"
        };

        long player = bitboardFrom("X", position);
        long opponent = bitboardFrom("O", position);
        long expected = 0L;
        long move = controller.placeTile(new Vector2(1, 3), 0L);
        long actual = controller.getFlipped(move, player, opponent);

        assertEquals(expected, actual, () -> "expected:\n" + boardString(expected) + "actual:\n" + boardString(actual));
    }
}