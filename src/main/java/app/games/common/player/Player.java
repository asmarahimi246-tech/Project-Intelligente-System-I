package app.games.common.player;

import app.games.common.move.Move;
// TODO: provide moves
public interface Player {

    String playerName = null;

    String getName();

    Move getMove();

    void setName();

}