package app.games.reversi.players.moveStrategies.reversiAi;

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
    private final ReversiBitboardController controller = new ReversiBitboardController();
    private final ReversiBitboardEvaluator evaluator = new ReversiBitboardEvaluator();

    // returning tuples takes performace
    private long bestMove;

    /**
     * Does a negamax to calculate the score of a board state
     * 
     * @param depth the depth to search to
     * @param ply how deep it currently is
     * @param currentBoard the current board
     * @param opponentBoard the opponent board
     * 
     * @return the score it calculated
     */
    private int negaMax(int depth, int ply, long currentBoard, long opponentBoard) {
        // get  moves of player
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
                // Integer.MAX_VALUE - 1 if the current player wins
                // 0 if draw
                // Integer.MIN_VALUE + 1 if opponent wins
                // max and min so exact solving is prioriticed
                return evaluator.evaluateEndState(currentBoard, opponentBoard);
            }

        // flip the players for next round to have opponent do a move
        return -negaMax(depth - 1, ply + 1, opponentBoard, currentBoard);
        }

        // nega max loop
        int max = Integer.MIN_VALUE;
        while (moves != 0) {
            // get move and remove it from moves
            long move = moves & -moves;
            moves ^= move;

            // get flipped tiles
            long flipped = controller.getFlipped(move, currentBoard, opponentBoard);

            // update ai board
            long newBoard = currentBoard | flipped | move;

            // update opponent board
            long newOpponentBoard = (opponentBoard ^ flipped);

            // the negamax thing
            // an opponent move has the inverse score of a player move
            // flip the players for next round to have opponent do a move
            int score = -negaMax(depth - 1, ply + 1, newOpponentBoard, newBoard);

            // get best move
            
            if (score > max) {
                max = score;
                if (ply == 0) {
                    bestMove = move;
                }
            }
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

        //TODO: repalace with itterative deepening
        int[] depths = {5};

        Vector2 bestPositon = null;

        // get the best move
        for (int depth : depths) {
            bestMove = 0L;
            
            negaMax(depth, 0, aiBoard, opponentBoard);
            bestPositon = controller.getTilePosition(bestMove);
        }

        return new ReversiMove(bestPositon);
    }

    @Override
    public Move getMove(Board board, Player player) {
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
