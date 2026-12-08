package app.games.reversi.players.moveStrategies.reversiAi;

import java.util.function.Predicate;

import app.games.framework.components.Bitboard;
import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.move.Move;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiAiBitboard;

/**
 * RandomAiStrategy
 */
public class ReversiAiStrategy implements MoveSrategy {
    private ReversiAiBitboard board;

    @Override
    public Move getMove(Board board, Player player) {
        // make the ai board
        Predicate<Tile> isAi = (Tile tile) -> 
            {if (tile.getOwner() == player) 
            {return true;}
            return false;};
        
        Bitboard aiBoard = new Bitboard(board, isAi);

        // make the opponent board
        Predicate<Tile> isOpponent = (Tile tile) -> 
            {if (tile.getOwner() != player && !tile.isEmpty()) 
            {return true;}
            return false;};
        
        Bitboard opponentBoard = new Bitboard(board, isOpponent);

        // add them to the controller
        this.board = new ReversiAiBitboard(aiBoard, opponentBoard);

        // TODO:
        return null;
    }
}
