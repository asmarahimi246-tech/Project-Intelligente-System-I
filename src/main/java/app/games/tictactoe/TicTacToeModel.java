package app.games.tictactoe;

import app.games.common.game.Board;
import app.games.common.game.GameModel;
import app.games.common.game.GameResult;

import static app.games.common.game.GameResult.*;

/**
 * The model for a tic tac toe game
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
public class TicTacToeModel extends GameModel {
    private final char[] board;
    private GameResult result; // win/loss/draw
    private boolean gameOver = false;
    private static final char[][] WINNING_LINES = {
            {'1', '2', '3'}, // horizontal
            {'4', '5', '6'},
            {'7', '8', '9'},
            {'1', '4', '7'}, // vertical
            {'2', '5', '8'},
            {'3', '6', '9'},
            {'1', '5', '9'}, // diagonal
            {'3', '5', '7'}
    };

    /**
     * Makes the model for a tic tac toe game
     */
    public TicTacToeModel() {
        super();
        board = new char[9];
        for (int i = 0; i < 9; i++) {
            board[i] = (char) ('0' + i+1);
        }
        super.board = this.board;
        super.sym1 = 'X';
        super.sym2 = 'O';
        super.currentSymbol = super.sym1;
        super.boardObj = new Board(board);
    }


    @Override
    protected boolean isGameOver() {
        return gameOver;
    }

    @Override
    protected boolean isWinningMove(char symbol) {

        for (char[] line : WINNING_LINES) {

            int l1 = line[0] - '1';
            int l2 = line[1] - '1';
            int l3 = line[2] - '1';

            if (board[l1] == symbol &&
                board[l2] == symbol &&
                board[l3] == symbol) {

                gameOver = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public GameResult checkGameResult() {

        if (isWinningMove(sym1) || isWinningMove(sym2)) {
            return WIN;
        }

        if (isBoardFull()) {
            return DRAW;
        }

        return null;
    }


}