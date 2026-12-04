package test.games.common.game;

import org.jetbrains.annotations.NotNull;
import test.games.common.player.Player;

// TODO: rules, boardObj and game state
public abstract class GameModel {
    protected Board boardObj;
    private GameResult result;
    private char currentSymbol;
    private boolean gameOver = false;


    protected boolean isValidMove(@NotNull Move move) {
        char[] board = boardObj.board();

        if (move.tile() < 0 ||
            move.tile() > board.length) {
            return false;
        }

        for (char c : board) {
            if (c != ' ') {
                return false;
            }
        }

        return true;
    }
    // check if move input is within boardObj limits &
    // if tile isn't already occupied

    protected Move placeMove(Move move) {

        return move;
    }
    // place symbol on boardObj

    protected boolean isGameOver() {

        return false;
    }
    // a player won
    // boardObj is full


    protected boolean isBoardFull() {
        char[] board = boardObj.board();

        for (char c : board) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }

    protected GameResult getResult() { return result; }

    protected abstract boolean isWinner(Player player);
    // win/loss/draw

    protected char getCurrentSymbol() {
        return currentSymbol;
    }
    // symbol whose turn it currently is X/O, Black/White, etc

    protected Board getBoard() {return boardObj;}

    public void setResult(GameResult result) {
        this.result = result;
    }
}

//Store the boardObj
//Keep track of the current player (X or O)
//Check if a move is valid
//Place a player's symbol on the boardObj
//Check if someone has won
//Check if the game is a draw
//Keep track of if the game is over