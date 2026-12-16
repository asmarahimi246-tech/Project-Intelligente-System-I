package app.games.reversi;

import app.games.common.game.GameModel;

public class ReversiModel extends GameModel {

    @Override
    protected boolean isGameOver() {
        return false;
    }

    @Override
    protected boolean isWinningMove(char symbol) {
        return false;
    }
}