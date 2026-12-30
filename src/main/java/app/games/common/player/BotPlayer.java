package app.games.common.player;

import app.games.common.move.Move;

import java.util.concurrent.ThreadLocalRandom;

/**
 * A bot
 */
public class BotPlayer implements Player {
    private final String name;

    /**
     * Makes a bot
     */
    public BotPlayer () {
        this.name = randomName();
    }

    // TODO: calculate move based on current board configuration

    @Override
    public Move getMove() {
        return new Move('3');
    }

    @Override
    public void setName(String name) {

    }

    /**
     * Gets a random name
     * 
     * @return the name
     */
    private String randomName() {
        return "Bot " + ThreadLocalRandom.current().nextInt(10000);
    }

    @Override
    public String getName() {
        return name;
    }

}