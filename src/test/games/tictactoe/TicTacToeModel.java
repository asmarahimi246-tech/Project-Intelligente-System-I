package test.games.tictactoe;

import test.games.common.game.Board;
import test.games.common.game.GameModel;
import test.games.common.game.GameResult;
import test.games.common.game.Move;
import test.games.common.player.Player;

public class TicTacToeModel extends GameModel {
    private final char[] board;
    private Board boardObj;
    private char currentSymbol; // X or O
    private GameResult result = null; // win/loss/draw
    private boolean gameOver = false;
    private final char[][] WINNING_LINES = {
            {'0', '1', '2'}, // horizontal
            {'3', '4', '5'},
            {'6', '7', '8'},
            {'0', '3', '6'}, // vertical
            {'1', '4', '7'},
            {'2', '5', '8'},
            {'0', '4', '8'}, // diagonal
            {'2', '4', '6'}
    };

    public TicTacToeModel() {
        super();
        board = new char[9];
        for (int i = 0; i < 9; i++) {
            char c = ' ';
            board[i] = c;
        }
        this.currentSymbol = 'X';
        super.boardObj = new Board(board);
    }

    @Override
    public Move placeMove(Move move) {
        // place symbol on board
        return move;
    }

    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    @Override
    public boolean isWinner(Player player) {
        for (char[] line : WINNING_LINES) {
            if (board[line[0]] == currentSymbol
                    && board[line[1]] == currentSymbol
                    && board[line[2]] == currentSymbol) {
                return true;
            }
        }
        return false;
    }

    @Override
    public GameResult getResult() {
        return null;
    }

    @Override
    public char getCurrentSymbol() {
        return currentSymbol;
    }

}