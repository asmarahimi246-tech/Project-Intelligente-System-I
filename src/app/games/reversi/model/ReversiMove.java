package app.games.reversi.model;

import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.move.Move;

/**
 * Move record for reversi
 * 
 * Having a record implement a interface feels wrong
 * 
 * Tells where a tile is going to be placed
 * Easy way to transport data
 * 
 * @param row of the tile
 * @param column of the tile
 */
public record ReversiMove(Vector2 position) implements Move {}