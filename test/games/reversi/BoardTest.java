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

class BoardTest {
    private final LocalPlayer currentPlayer = new LocalPlayer(null);
    private final LocalPlayer opponent = new LocalPlayer(null);
    private ReversiBoard board;

    /**
     * Makes the board
     */
    @BeforeEach
    void makeBoard() {
        board = new ReversiBoard();
        board.getByPos(new Vector2(3, 3)).setOwner(currentPlayer);
        board.getByPos(new Vector2(4, 4)).setOwner(currentPlayer);
        board.getByPos(new Vector2(3, 4)).setOwner(opponent);
        board.getByPos(new Vector2(4, 3)).setOwner(opponent);
    }

    /**
     * Test starting moves for player
     */
    @Test
    void playerStartingMoves() {
        Set<Vector2> actual = positionsOf(
                board.getValidTilesToPlaceOn(currentPlayer));

        assertEquals(Set.of(
                new Vector2(2, 4),
                new Vector2(3, 5),
                new Vector2(4, 2),
                new Vector2(5, 3)
        ), actual);
    }

    /**
     * Test starting moves for opponent
     */
    @Test
    void opponentStartingMoves() {
        Set<Vector2> actual = positionsOf(
                board.getValidTilesToPlaceOn(opponent));

        assertEquals(Set.of(
                new Vector2(2, 3),
                new Vector2(3, 2),
                new Vector2(4, 5),
                new Vector2(5, 4)
        ), actual);
    }

    /**
     * Test if it doesnt return occupied tiles
     */
    @Test
    void occupiedTilesAreNotValidMoves() {
        ArrayList<Tile> tiles = board.getValidTilesToPlaceOn(currentPlayer);

        assertFalse(tiles.contains(board.getByPos(new Vector2(3, 3))));
        assertFalse(tiles.contains(board.getByPos(new Vector2(3, 4))));
    }

    /**
     * Test if there is an opponenet adjecent to the tile
     */
    @Test
    void aTileWithoutAnAdjacentOpponentIsNotValid() {
        ArrayList<Tile> tiles = board.getValidTilesToPlaceOn(currentPlayer);

        assertFalse(tiles.contains(board.getByPos(new Vector2(0, 0))));
    }

    /**
     * Gets the possitions of the tiles
     * @param tiles the tiles
     * @return the possitions
     */
    private Set<Vector2> positionsOf(ArrayList<Tile> tiles) {
        return tiles.stream()
                .map(Tile::getPosition)
                .collect(Collectors.toSet());
    }
}