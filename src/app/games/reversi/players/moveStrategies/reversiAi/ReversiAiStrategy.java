package app.games.reversi.players.moveStrategies.reversiAi;

import java.util.ArrayList;
import java.util.function.Predicate;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.move.Move;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.reversi.model.ReversiBoard;
import app.games.reversi.model.ReversiMove;
import app.games.framework.components.BitboardFactory;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiBitboardController;
import app.games.reversi.players.moveStrategies.reversiAi.model.ReversiBitboardEvaluator;
import app.util.Logger;

/**
 * RandomAiStrategy
 * Sources:
 *      Negamax: https://chessprogramming.org/Negamax
 */
public class ReversiAiStrategy implements MoveSrategy {
    private Player ai;
    private final ReversiBitboardController controller = new ReversiBitboardController();
    private final ReversiBitboardEvaluator evaluator = new ReversiBitboardEvaluator();

    /**
     * Does a negamax to calculate the score of a board state
     * 
     * TODO: check if index to vector possition is correct (might be a pain)
     * 
     * TODO: check if exact solving has correct logical thinking behind it
     * 
     * @param depth the depth to search to
     * @param currentBoard the current board
     * @param opponentBoard the opponent board
     * 
     * @return the score it calculated
     */
    private int negaMax(int depth, long currentBoard, long opponentBoard) {
        // get  moves of player and opponent
        long moves = controller.getMoves(currentBoard, opponentBoard);
        long opponentMoves;

        // base cases
        // dept = 0
        if ( depth == 0 ) {
            opponentMoves = controller.getMoves(opponentBoard, currentBoard);
            return evaluator.evaluate(currentBoard, opponentBoard, moves, opponentMoves);
        }


        // current player has no moves
        // skip this player
        if (moves == 0) {

            opponentMoves = controller.getMoves(opponentBoard, currentBoard);

            // opponent also has no moves game end
            if (opponentMoves == 0) {
                // check who wins
                // Integer.MAX_VALUE if the current player wins
                // 0 if draw
                // Integer.MIN_VALUE if opponent wins
                // max and min so exact solving is prioriticed
                return evaluator.evaluateEndState(currentBoard, opponentBoard);
            }

        // flip the players for next round to have opponent do a move
        return -negaMax(depth - 1, opponentBoard, currentBoard);
        }

        // nega max loop
        int max = Integer.MIN_VALUE;
        while (moves != 0) {
            // get move and remove it from moves
            long move = moves & -moves;
            moves ^= move;

            // make a move
            // get move as index starting from end
            int index = Long.numberOfTrailingZeros(move);

            // index to seperate x and y
            int x = index % 8;
            int y = index / 8;

            // place using position vector
            Vector2 position = new Vector2(x, y);
            long newBoard = controller.placeTile(position, currentBoard);
            // TODO: flip

            // the negamax thing
            // an opponent move has the inverse score of a player move
            // flip the players for next round to have opponent do a move
            int score = -negaMax(depth - 1, opponentBoard, newBoard);

            // get best move
            max = Math.max(max, score);
        }
        return max;
    }


    /**
     * Gets the best move
     * 
     * @param board the current board
     * @param aiBoard the ai bitboard
     * @param opponentBoard the opponent bitboard
     * 
     * 
     * @return the best move
     */
    public ReversiMove getBestMove (ReversiBoard board, long aiBoard, long opponentBoard) {

        ArrayList<Tile> tiles = board.getValidTilesToPlaceOn(ai);

        //TODO: repalace with itterative deepening
        int[] depths = {5};

        int bestScore = Integer.MIN_VALUE;
        Vector2 bestPositon = null;

        for (int depth : depths) {
            for (Tile tile : tiles) {
                // player does move
                long newBoard = controller.placeTile(tile.position, aiBoard);
                //TODO: flip

                // get score from opponent doing move
                int score = -negaMax(depth, opponentBoard, newBoard);

                // get the best score
                if (score > bestScore) {
                    bestScore = score;
                    bestPositon = tile.getPosition();
                }
            }
        }
        return new ReversiMove(bestPositon);
    }

    @Override
    public Move getMove(Board board, Player player) {
        ai = player;
        long aiBoard;
        long opponentBoard;

        // get the tiles of the ai using a predicate
        Predicate<Tile> aiPredicate = (Tile tile) -> {
            if (tile.getOwner() == player ) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory aiBoardFactory = new BitboardFactory(board, aiPredicate);
        aiBoard = aiBoardFactory.getBoard();

        // get the tiles of the opponent using a predicate
        Predicate<Tile> opponentPredicate = (Tile tile) -> {
            if (tile.getOwner() != player && !tile.isEmpty()) {
                return true;
            } else {
                return false;
            }
            };
        BitboardFactory opponentBoardFactory = new BitboardFactory(board, opponentPredicate);
        opponentBoard = opponentBoardFactory.getBoard();

        // get the best move
        ReversiMove move = getBestMove((ReversiBoard) board, aiBoard, opponentBoard);

        Vector2 possition = move.position();
        Logger.logDebug(possition.toString());
        
        return move;
    }
}
