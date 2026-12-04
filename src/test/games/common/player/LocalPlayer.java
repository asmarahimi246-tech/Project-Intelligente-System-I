package test.games.common.player;

import test.games.common.game.Move;

public class LocalPlayer implements Player {
    private String name;


    public LocalPlayer() {}

    // TODO: get input from cli or gui
    @Override
    public Move getMove() {
        int input = 1;

        return new Move(input);
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}