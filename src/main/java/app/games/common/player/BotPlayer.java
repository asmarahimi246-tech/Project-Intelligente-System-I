package app.games.common.player;

import app.games.common.move.Move;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ThreadLocalRandom;

public class BotPlayer implements Player {
    private final String name;

    public BotPlayer () {
        this.name = randomName();
    }

    // TODO: calculate move based on current board configuration

    @Override
    public Move getMove() {
        return new Move('3');
    }

    @Override
    public void setName() {

    }

    private @NotNull String randomName() {
        return "Bot " + ThreadLocalRandom.current().nextInt(10000);
    }

    @Override
    public String getName() {
        return name;
    }

}