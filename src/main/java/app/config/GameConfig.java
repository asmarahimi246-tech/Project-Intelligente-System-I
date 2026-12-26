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
    private final PlayerType player1;
    private final PlayerType player2;

    /**
     * TODO: players as list
     * Makes a config
     * 
     * @param mode the mode
     * @param type the type
     * @param player1 first player
     * @param player2 second player
     */
    public GameConfig(GameMode mode,
                      GameType type,
                      PlayerType player1,
                      PlayerType player2) {
        this.mode = mode;
        this.type = type;
        this.player1 = player1; // you/user
        this.player2 = player2; // opponent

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
    public PlayerType getP1Type() { return player1; }

    /**
     * TODO: as list
     * Gets the player type
     * 
     * @return the player type
     */
    public PlayerType getP2Type() { return player2; }

    /**
     * Gets the game mode
     * 
     * @return the game mode
     */
    public GameMode getMode() { return mode; }
}