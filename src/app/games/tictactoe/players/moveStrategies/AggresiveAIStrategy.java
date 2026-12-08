package app.games.tictactoe.players.moveStrategies;

import java.util.function.BiPredicate;

import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.exceptions.IlligalBoardStateException;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.tictactoe.model.TicTacToeMove;
import app.games.tictactoe.players.LocalPlayer;
import app.util.Logger;

/**
 * AI
 */
public class AggresiveAIStrategy implements MoveSrategy {
    // ai player
    private Player aIPlayer;
    // opponent player
    private Player simulatedOpponent;

    private BiPredicate<Board, Vector2> isOpponent = (board, position) -> (!board.getByPos(position).isEmpty() && !(board.getByPos(position).getOwner() == aIPlayer));
    private BiPredicate<Board, Vector2> isAi = (board, position) -> (!board.getByPos(position).isEmpty() && (board.getByPos(position).getOwner() == aIPlayer));


    /**
     * A move score
     */
    private record MoveScore (int endResult, int possibleWins) {}

    /**
     * Does a minimax
     * 
     * @param board the board
     * @param ownMove if its the move of the ai
     * 
     * @return a MoveScore
     */
    private MoveScore minimax(Board board, boolean ownMove) {

        // evaluate the board
        // returns 1 (AI) if 3 in a row
        // returns -1 (Opponent) if 3 in a row
        int score = evaluateBoard(board);

        // check if someone has won
        if (score == 1) {
            // ai won
            MoveScore winScore = new MoveScore(1, 1); 
            return winScore;
        } else if (score == -1) {
            // opponent won
            MoveScore lossScore = new MoveScore(-1, 0); 
            return lossScore;
        }

        // checks if the board is full
        if (board.isFull()) {
            // draw
            MoveScore drawScore = new MoveScore(0, 0); 
            return drawScore;
        }

        // aiMode
        if (ownMove) {

            // calculate the best ai move
            int maxPossibleWins = 0;
            int endScore = Integer.MIN_VALUE;

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    Vector2 position = new Vector2(row, col);
                    if (board.getByPos(position).isEmpty()) {
                        // copy board
                        Board copy = board.copy();

                        // place tile in the copy
                        Tile toPlace = copy.getByPos(position);
                        
                        toPlace.setOwner(aIPlayer);

                        // calculate score in new branch
                        MoveScore result = minimax(copy, false);

                        // check if its the best endscore
                        endScore = Math.max(result.endResult, endScore);

                        // check if its the best with most possible wins
                        if (result.endResult == 1) { 
                            if (result.possibleWins > maxPossibleWins) {
                                maxPossibleWins = result.possibleWins;
                            }
                        }
                    }
                }
            }
            MoveScore toReturn = new MoveScore(endScore, maxPossibleWins + endScore);
            return toReturn;
        } else {

            // calculate the best oppoment move
            int maxPossibleWins = 0;
            int endScore = Integer.MAX_VALUE;

            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    Vector2 position = new Vector2(row, col);
                    if (board.getByPos(position).isEmpty()) {
                        // copy board
                        Board copy = board.copy();

                        // place tile in the copy
                        Tile toPlace = copy.getByPos(position);
                        
                        toPlace.setOwner(simulatedOpponent);

                        // calculate score in new branch
                        MoveScore result = minimax(copy, true);

                        // check if its the best endscore (for the opponent)
                        endScore = Math.min(result.endResult, endScore);

                        // check if its the best with most possible wins
                        if (result.endResult == 1) { 
                            if (result.possibleWins > maxPossibleWins) {
                                maxPossibleWins = result.possibleWins;
                            }
                        }
                    }
                }
            }
            MoveScore toReturn = new MoveScore(endScore, maxPossibleWins + 0);
            return toReturn;
        }
    }

    /**
     * Calculates the best move
     *
     * @param board the board
     * @return the move
     */
    public TicTacToeMove calculateBestMove(Board board) {
        int bestScore = 0;
        int endScore = Integer.MIN_VALUE;
        TicTacToeMove bestMove = null;

        // start a tree of moves at every tile
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Vector2 position = new Vector2(row, col);
                if (board.getByPos(position).isEmpty()) {
                    
                    // copy board
                    try {
                        Board copy = board.copy();  
                        // place tile in the copy
                        copy.getByPos(position).setOwner(aIPlayer);

                        // calculate score in new branch
                        MoveScore score = minimax(copy, false);

                        Logger.logDebug("TILE CHECKED: (" + row + "," + col + ") end:" + score.endResult + " possible wins:" + score.possibleWins);

                        // check if the end result is good
                        if (score.endResult >= endScore) {
                            endScore = score.endResult;

                            // check if a winning move allows the most possible wins
                            if (score.possibleWins > bestScore && endScore == 1) {
                                // get the best move
                                bestScore = score.possibleWins;
                                bestMove = new TicTacToeMove(position);
                            } else {
                                bestMove = new TicTacToeMove(position);
                            }
                        }

                    // check for a dirrect win
                    //int directWinScore = evaluateBoard(board); 
                    } catch (IlligalBoardStateException e) {
                        Logger.logErr("Board is null", e);
                    }
                }
            }
        }
        
        return bestMove;
    }

    /**
     * @param board the board
     * 
     * @return 1 if the ai wins, -1 if the simulated opponent wins, 0 if its a draw
     */
    private int evaluateBoard(Board board) {

        // checks cols
        for (int row = 0; row < 3; row++) {
            // check for ai
            if (isAi.test(board, new Vector2(row, 0)) && isAi.test(board, new Vector2(row, 1)) && isAi.test(board, new Vector2(row, 2))) {
                return 1;
            }

            // check for opponent
            if (isOpponent.test(board, new Vector2(row, 0)) && isOpponent.test(board, new Vector2(row, 1)) && isOpponent.test(board, new Vector2(row, 2))) {
                return -1;
            }
        }


        // checks rows
        for (int col = 0; col < 3; col++) {
            // check for ai
            if (isAi.test(board, new Vector2(0, col)) && isAi.test(board, new Vector2(1, col)) && isAi.test(board, new Vector2(2, col))) {
                return 1;
            }

            // check for opponent
            if (isOpponent.test(board, new Vector2(0, col)) && isOpponent.test(board, new Vector2(1, col)) && isOpponent.test(board, new Vector2(2, col))) {
                return -1;
            }
        }


        // checks diagonal top left to bottom right
        // check for ai
        if (isAi.test(board, new Vector2(0, 0)) && isAi.test(board, new Vector2(1, 1)) && isAi.test(board, new Vector2(2, 2))) {
            return 1;
        }

        // check for opponent
        if (isOpponent.test(board, new Vector2(0, 0)) && isOpponent.test(board, new Vector2(1, 1)) && isOpponent.test(board, new Vector2(2, 2))) {
            return -1;
        }


        // checks diagonal top right to bottom left
        // check for ai
        if (isAi.test(board, new Vector2(2, 0)) && isAi.test(board, new Vector2(1, 1)) && isAi.test(board, new Vector2(0, 2))) {
            return 1;
        }

        // check for opponent
        if (isOpponent.test(board, new Vector2(2, 0)) && isOpponent.test(board, new Vector2(1, 1)) && isOpponent.test(board, new Vector2(0, 2))) {
            return -1;
        }


        // no one can win
        return 0;
    }

    /**
     * Gets a move generated by the ai
     *
     * @param board the board
     * @return the move
     */
    @Override
    public TicTacToeMove getMove(Board board, Player player) {
        Logger.logDebug("Agressive ai is doing a move");

        simulatedOpponent = new LocalPlayer(this);
        simulatedOpponent.setName("S");

        // checks who self is
        aIPlayer = player;

        return calculateBestMove(board);
    }
}
