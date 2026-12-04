package test.games.common.player;

import org.jetbrains.annotations.NotNull;
import test.games.common.game.Move;

import java.util.concurrent.ThreadLocalRandom;

public class BotPlayer implements Player {
    private final String name;

    public BotPlayer () {
        this.name = randomName();
    }

    // TODO: calculate move based on current board configuration


    @Override
    public Move getMove() {
        return null;
    }

    private @NotNull String randomName() {
        return "Bot " + ThreadLocalRandom.current().nextInt(10000);
    }

    @Override
    public String getName() {
        return name;
    }

}