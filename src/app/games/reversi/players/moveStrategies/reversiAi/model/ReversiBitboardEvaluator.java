package app.games.reversi.players.moveStrategies.reversiAi.model;

/**
 * ReversiBitboardEvaluator
 * 
 * Evaluates a reversi board
 *      Sources:
 *          Weights: https://www.scribd.com/document/353439817/An-Analysis-of-Heuristics-in-Othello?v=0.790#google_vignette&page=7
 *              Usage: used the weight from this paper for our ai except for the fragmentation weight
 *          Heuristic: https://kartikkukreja.wordpress.com/2013/03/30/heuristic-function-for-reversiothello/
 *              Usage: for calculating the heuristics
 */
public class ReversiBitboardEvaluator {
    private static final long CORNERS_MASK = 0x8100000000000081L;

    /**
     * Makes an evaluator
     */
    public  ReversiBitboardEvaluator () {

    }
    

    /**
     * Evaluates the board in reference to the current player
     * 
     * @param currentBoard the board of the current player
     * @param opponentBoard the board of the opponent
     * @param precalculatedMoves precalculated player moves 
     * @param precalculatedOpponentMoves precalculated opponent moves
     * 
     * @return a score based on the board state
     */
    public int evaluate(long currentBoard, long opponentBoard, long precalculatedMoves, long precalculatedOpponentMoves) {
        // mobility
        int myMoves = Long.bitCount(precalculatedMoves);
        int oppMoves = Long.bitCount(precalculatedOpponentMoves);
        int totalMoves = myMoves + oppMoves;
        int mobility = (totalMoves != 0) ? (100 * (myMoves - oppMoves)) / totalMoves : 0;
        int mobilityWeight = 5;

        // corner
        int myCorners = Long.bitCount((currentBoard | precalculatedMoves) & CORNERS_MASK);
        int oppCorners = Long.bitCount((opponentBoard | precalculatedOpponentMoves) & CORNERS_MASK);
        int totalCorners = myCorners + oppCorners;
        int corner = (totalCorners != 0) ? (100 * (myCorners - oppCorners)) / totalCorners : 0;
        int cornerWeight = 30;

        // TODO: other scores
        // stability
        int stability;
        int stabilityWeight = 25;

        // fragmentation
        int fragmentation;
        int fragmentationWeight;


        int finalScore = mobilityWeight * mobility + cornerWeight * corner;
        return finalScore;
    }

    /**
     * Evaluates the board in reference to the current player
     * 
     * @param currentBoard the board of the current player
     * @param opponentBoard the board of the opponent
     * 
     * @return Integer.MAX_VALUE if the current player wins, 0 if draw, Integer.MIN_VALUE if opponent wins
     */
    public int evaluateEndState(long currentBoard, long opponentBoard) {
        int scorePlayer = Long.bitCount(currentBoard);
        int scoreOpponent = Long.bitCount(opponentBoard);

        if (scorePlayer > scoreOpponent) {
            return Integer.MAX_VALUE - 1;
        } else if (scoreOpponent > scorePlayer) {
            return Integer.MIN_VALUE + 1;
        } else {
            return 0;
        }
    }
}
