package test.games.reversi;

import test.games.common.game.GameModel;
import test.games.common.player.Player;

public class ReversiModel extends GameModel {
    @Override
    protected boolean isWinner(Player player) {
        return false;
    }
}