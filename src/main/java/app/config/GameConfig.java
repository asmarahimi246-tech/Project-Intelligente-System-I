package app.config;

import app.config.options.GameMode;
import app.config.options.GameType;
import app.config.options.PlayerType;

/**
 * The config needed for making a game
 */
public class GameConfig {

    private final GameMode mode;
    private final GameType type;
    private final PlayerType p1;
    private final PlayerType p2;

    /**
     * TODO: players as list
     * Makes a config
     *  @param mode the mode
     *
     * @param type the type
     * @param p1   first player
     * @param p2   second player
     */
    public GameConfig(GameMode mode,
                      GameType type,
                      PlayerType p1,
                      PlayerType p2) {
        this.mode = mode;
        this.type = type;
        this.p1 = p1; // you/user
        this.p2 = p2; // opponent
    }

    @Override
    public String toString() {
        return """
                Game: %s
                Mode: %s
                Player 1: %s
                Player 2: %s
                """.formatted(type, mode,
                p1, p2);
    }

    /**
     * Gets the game type
     * 
     * @return the game type
     */
    public GameType getType() { return type; }

    /**
     * TODO: as list
     * Gets the player type
     * 
     * @return the player type
     */
    public PlayerType getP1Type() { return p1; }

    /**
     * TODO: as list
     * Gets the player type
     * 
     * @return the player type
     */
    public PlayerType getP2Type() { return p2; }

    /**
     * Gets the game mode
     * 
     * @return the game mode
     */
    public GameMode getMode() { return mode; }

}