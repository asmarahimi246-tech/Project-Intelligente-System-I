package app.games.tictactoe.model;

import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.move.Move;

/**
 * Move record for tic tac toe
 * 
 * Having a record implement a interface feels wrong
 * 
 * Tells where a tile is going to be placed
 * Easy way to transport data
 * 
 * @param position the position of the tile
 */
public record TicTacToeMove(Vector2 position) implements Move {}