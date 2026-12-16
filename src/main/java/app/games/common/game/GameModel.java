package app.games.common.game;

import app.games.common.move.Move;
import org.jetbrains.annotations.NotNull;

// TODO: rules, boardObj and game state
public abstract class GameModel {
    protected Board boardObj;
    protected char[] board;
    protected char sym1;
    protected char sym2;
    private GameResult result;
    protected char currentSymbol;
    private boolean gameOver = false;

    boolean isValidMove(@NotNull Move move) {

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
    // check if move input is within boardObj limits &
    // if tile isn't already occupied

    void placeMove(Move move) {
        board[move.tile()-1] = currentSymbol;
    }
    // place symbol on boardObj

    protected abstract boolean isGameOver();
    // a player won
    // boardObj is full


    boolean isBoardFull() {

        for (char c : board) {
            if (c == ' ') {
                return false;
            }
        }
        return true;
    }

    GameResult getResult() {
        return result;
    }

    protected abstract boolean isWinningMove(char symbol);
    // win/loss/draw

    char getCurrentSymbol() {
        return currentSymbol;
    }
    // symbol whose turn it currently is X/O, Black/White, etc

    Board getBoard() {
        return boardObj;
    }

    void setResult(GameResult result) {
        this.result = result;
    }

    void switchSymbol() {
        if (currentSymbol == sym1) {
            currentSymbol = sym2;
        } else {
            currentSymbol = sym1;
        }
    }
}
//Store the boardObj
//Keep track of the current player (X or O)
//Check if a move is valid
//Place a player's symbol on the boardObj
//Check if someone has won
//Check if the game is a draw
//Keep track of if the game is over