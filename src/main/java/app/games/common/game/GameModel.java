package app.games.common.game;

import app.games.common.move.Move;

// TODO: rules, boardObj and game state
/**
 * The model for a game
 * 
 * contains rules
 * Store the boardObj
 * Keep track of the current player (X or O)
 * Check if a move is valid
 * Place a player's symbol on the boardObj
 * Check if someone has won
 * Check if the game is a draw
 * Keep track of if the game is over
 */
public abstract class GameModel {
    protected Board boardObj;
    protected char[] board;
    protected char sym1;
    protected char sym2;
    private GameResult result;
    protected char currentSymbol;
    private boolean gameOver = false;

    /**
     * Checks if a move is valid
     * 
     * @param move the move to check
     * @return true if its valid
     */
    public boolean isValidMove(Move move) {
        // check if move input is within boardObj limits &
        // if tile isn't already occupied

        if (move.tile() < 1 ||
                move.tile() > board.length) {
            return false;
        }

        char tile = (char) ('0' + move.tile());

        for (char c : board) {
            if (c == tile) {
                return true;
            }
        }

        return false;
    }

    /**
     * Places a move on the board
     * @param move
     */
    public void placeMove(Move move) {
        // place symbol on boardObj
        board[move.tile()-1] = currentSymbol;
    }

    /**
     * Checks if the game is over
     * 
     * @return true if the game is over
     */
    protected abstract boolean isGameOver();


    /**
     * Checks if the board is full
     * 
     * @return true if its full
     */
    public boolean isBoardFull() {

        for (char c : board) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Gets the game results
     * 
     * @return the results
     */
    public GameResult getResult() {
        return result;
    }

    /**
     * Checks if its the winning move
     * 
     * @param symbol the symbol?
     * @return true if its a winning move
     */
    protected abstract boolean isWinningMove(char symbol);
    // win/loss/draw

    /**
     * Gets the current symbol
     * 
     * @return the symbol whose turn it currently is X/O, Black/White, etc
     */
    public char getCurrentSymbol() {
        return currentSymbol;
    }

    /**
     * Gets the board
     * @return the board
     */
    public Board getBoard() {
        return boardObj;
    }

    /**
     * Sets the result
     * @param result the result
     */
    public void setResult(GameResult result) {
        this.result = result;
    }

    public abstract GameResult checkGameResult();

    /**
     * Swaps symbols
     */
    public void switchSymbol() {
        if (currentSymbol == sym1) {
            currentSymbol = sym2;
        } else {
            currentSymbol = sym1;
        }
    }
}