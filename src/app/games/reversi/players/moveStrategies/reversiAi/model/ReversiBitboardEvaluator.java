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
    private static final int[][] STATIC_WEIGHTS = {
        {1,0,0,0,0,0,0,1},
        {0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0},
        {0,0,0,0,0,0,0,0},
        {1,0,0,0,0,0,0,1}
    };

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
        int mobility = Long.bitCount(precalculatedMoves)/(1 + Long.bitCount(precalculatedOpponentMoves));
        int mobilityWeight = 5;

        // corner
        int corner = getCornerScore(currentBoard) + getCornerScore(precalculatedMoves) - getCornerScore(precalculatedOpponentMoves);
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
     * Gets a score using static weights
     * 
     * @param board the board to check
     * 
     * @return the ampunt of corners
     */
    private int getCornerScore(long board) {
    int score = 0;

    while (board != 0) {
        int index = Long.numberOfTrailingZeros(board);
        board &= board - 1; // clear lowest set bit

        int x = index % 8;
        int y = index / 8;
        score += STATIC_WEIGHTS[y][x];
    }

    return score;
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
        int scoreOpponent = Long.bitCount(currentBoard);

        if (scorePlayer > scoreOpponent) {
            return Integer.MAX_VALUE - 1;
        } else if (scoreOpponent > scorePlayer) {
            return Integer.MIN_VALUE + 1;
        } else {
            return 0;
        }
    }
}
