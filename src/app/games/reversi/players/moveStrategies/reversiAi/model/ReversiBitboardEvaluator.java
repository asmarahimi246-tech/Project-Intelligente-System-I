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
 *          Parallel prefix doubling (Kogge-Stone): https://chessprogramming.org/Parallel_Prefix_Algorithms
 *              Usage: black magic raycasts somehow it can skip tiles. how? dont know it just does
 *          TODO: look at it reimplement etc
 * 
 *      AI usage:
 *          Ai used for generating shifts and masks
 */
public class ReversiBitboardEvaluator {
    // Corners: (0,0), (7,0), (0,7), (7,7)
    private static final long CORNERS_MASK    = 0x8100000000000081L;

    // Single outer edges
    private static final long TOP_EDGE        = 0xFF00000000000000L; // y = 0 (bits 63..56)
    private static final long BOTTOM_EDGE     = 0x00000000000000FFL; // y = 7 (bits 7..0)
    private static final long LEFT_EDGE       = 0x8080808080808080L; // x = 0 (MSB of each byte)
    private static final long RIGHT_EDGE      = 0x0101010101010101L; // x = 7 (LSB of each byte)

    // Combined outer edges
    private static final long TOP_BOTTOM_EDGE = 0xFF000000000000FFL; // TOP_EDGE | BOTTOM_EDGE
    private static final long LEFT_RIGHT_EDGE = 0x8181818181818181L; // LEFT_EDGE | RIGHT_EDGE
    private static final long ALL_EDGES       = 0xFF818181818181FFL; // TOP_BOTTOM_EDGE | LEFT_RIGHT_EDGE

    // Inverted horizontal masks to prevent wrap-around across rows
    private static final long NOT_LEFT_EDGE   = 0x7F7F7F7F7F7F7F7FL; // ~LEFT_EDGE (masks out x = 0)
    private static final long NOT_RIGHT_EDGE  = 0xFEFEFEFEFEFEFEFEL; // ~RIGHT_EDGE (masks out x = 7)

    // Weights
    // TODO: train weights
    // TODO: dynamic weights
    private int mobilityWeight = 5;
    private int cornerWeight = 30;
    // we use a different way of calculating stability so the weight was obtained experimentaly
    private int stabilityWeight = 15;
    private int fragmentationWeight;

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

        // corner
        int myCorners = Long.bitCount((currentBoard | precalculatedMoves) & CORNERS_MASK);
        int oppCorners = Long.bitCount((opponentBoard | precalculatedOpponentMoves) & CORNERS_MASK);
        int totalCorners = myCorners + oppCorners;
        int corner = (totalCorners != 0) ? (100 * (myCorners - oppCorners)) / totalCorners : 0;

        // stability
        long myUnstable = getUnstableDiscs(precalculatedOpponentMoves, opponentBoard, currentBoard);
        long oppUnstable = getUnstableDiscs(precalculatedMoves, currentBoard, opponentBoard);
        long myPermanent = getPermanentStableDiscs(currentBoard);
        long oppPermanent = getPermanentStableDiscs(opponentBoard);
        int myStability = Long.bitCount(myPermanent) - Long.bitCount(myUnstable);
        int oppStability = Long.bitCount(oppPermanent) - Long.bitCount(oppUnstable);
        int totalStability = Math.abs(myStability) + Math.abs(oppStability);
        int stability = (totalStability != 0) ? (100 * (myStability - oppStability)) / totalStability : 0;
        

        // TODO: other scores
        // fragmentation
        int fragmentation;
        int fragmentationWeight;


        int finalScore = mobilityWeight * mobility + cornerWeight * corner + stabilityWeight * stability;
        return finalScore;
    }

    /**
     * gets the amount of fragments that are on a board
     * TODO: this
     * 
     * @param currentBoard the board to check
     * @return the amount of fragments
     */
    private int getFragmentAmount(long currentBoard) {
        throw new UnsupportedOperationException("yes");
    }

    /**
     * Gets the amount of discs that can be flipped in the next turn
     * 
     * @param moves the moves to do
     * @param currentBoard the currentboard
     * @param opponentBoard the opponentboard
     * @return the amount of tiles that can be flipped
     */
    private long getUnstableDiscs(long moves, long currentBoard, long opponentBoard) {
        if (moves == 0L) {
            return 0L;
        }

        long maskL = opponentBoard & NOT_LEFT_EDGE;
        long maskR = opponentBoard & NOT_RIGHT_EDGE;

        return (rayRight(moves, maskL, 1) & rayLeft(currentBoard, maskR, 1))
             | (rayLeft(moves, maskR, 1) & rayRight(currentBoard, maskL, 1))
             | (rayRight(moves, opponentBoard, 8) & rayLeft(currentBoard, opponentBoard, 8))
             | (rayLeft(moves, opponentBoard, 8) & rayRight(currentBoard, opponentBoard, 8))
             | (rayRight(moves, maskL, 9) & rayLeft(currentBoard, maskR, 9))
             | (rayLeft(moves, maskR, 9) & rayRight(currentBoard, maskL, 9))
             | (rayRight(moves, maskR, 7) & rayLeft(currentBoard, maskL, 7))
             | (rayLeft(moves, maskL, 7) & rayRight(currentBoard, maskR, 7));
    }

    /**
     * Finds corners and discs anchored to them
     *
     * @param board the player's bitboard
     * @return a bitboard of permanently stable discs
     */
    private long getPermanentStableDiscs(long board) {
        // cannot have corner-anchored stable discs without owning at least one corner
        long stableDiscs = board & CORNERS_MASK;
        if (stableDiscs == 0L) {
            return 0L;
        }

        // black magic below v
        // no clue what its doing

        // 1. Expand along the four outer edges starting from captured corners
        long horizontalLeftMask  = board & TOP_BOTTOM_EDGE & NOT_LEFT_EDGE;
        long horizontalRightMask = board & TOP_BOTTOM_EDGE & NOT_RIGHT_EDGE;
        long verticalEdgeMask    = board & LEFT_RIGHT_EDGE;

        stableDiscs |= rayRight(stableDiscs, horizontalLeftMask, 1)
                     | rayLeft(stableDiscs, horizontalRightMask, 1)
                     | rayRight(stableDiscs, verticalEdgeMask, 8)
                     | rayLeft(stableDiscs, verticalEdgeMask, 8);

        // 2. Expand inward: a disc is stable if protected along all 4 axes
        long previousStableDiscs = stableDiscs;
        while (stableDiscs != previousStableDiscs) {
            previousStableDiscs = stableDiscs;
            long stableWithoutLeftEdge  = stableDiscs & NOT_LEFT_EDGE;
            long stableWithoutRightEdge = stableDiscs & NOT_RIGHT_EDGE;

            long protectedHorizontal = ((stableWithoutLeftEdge >>> 1) | LEFT_EDGE) | ((stableWithoutRightEdge << 1) | RIGHT_EDGE);

            long protectedVertical = ((stableDiscs >>> 8) | TOP_BOTTOM_EDGE) | ((stableDiscs << 8) | TOP_BOTTOM_EDGE);

            long protectedMainDiagonal = ((stableWithoutLeftEdge >>> 9) | LEFT_EDGE | TOP_BOTTOM_EDGE) | ((stableWithoutRightEdge << 9) | RIGHT_EDGE | TOP_BOTTOM_EDGE);

            long protectedAntiDiagonal = ((stableWithoutRightEdge >>> 7) | RIGHT_EDGE | TOP_BOTTOM_EDGE) | ((stableWithoutLeftEdge << 7) | LEFT_EDGE | TOP_BOTTOM_EDGE);

            stableDiscs |= board
                         & protectedHorizontal
                         & protectedVertical
                         & protectedMainDiagonal
                         & protectedAntiDiagonal;
        }

        return stableDiscs;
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

    /**
     * Right raycast with 3 rays
     *
     * @param start start
     * @param mask mask
     * @param shift shift
     * 
     * @return ray
     */
    private long rayRight(long start, long mask, int shift) {
        long ray = (start >>> shift) & mask;
        ray |= (ray >>> shift) & mask;
        long mask2 = mask & (mask >>> shift);
        ray |= (ray >>> (shift << 1)) & mask2;
        ray |= (ray >>> (shift << 1)) & mask2;
        return ray;
    }

    /**
     * Left raycast with 3 rays
     *
     * @param start start
     * @param mask mask
     * @param shift shift
     * 
     * @return ray
     */
    private long rayLeft(long start, long mask, int shift) {
        long ray = (start << shift) & mask;
        ray |= (ray << shift) & mask;
        long mask2 = mask & (mask << shift);
        ray |= (ray << (shift << 1)) & mask2;
        ray |= (ray << (shift << 1)) & mask2;
        return ray;
    }
}
