package app.config;

import app.config.options.PlayerType;
import app.games.common.move.PlayerInput;
import app.games.common.player.BotPlayer;
import app.games.common.player.LocalPlayer;
import app.games.common.player.OnlinePlayer;
import app.games.common.player.Player;

import java.util.LinkedList;
import java.util.List;

/**
 * Does the setup for a player
 */
public class PlayerSetup {

    private PlayerInput playerInput = new PlayerInput();
    private final GameConfig config;
    private final PlayerType p1Type;
    private final PlayerType p2Type;
    private final List<Player> players = new LinkedList<>();

    /**
     * Makes the setup for a player based on the game config
     * 
     * @param config the config of the game
     */
    public PlayerSetup(GameConfig config) {
        this.config = config;
        p1Type = config.getP1Type();
        p2Type = config.getP2Type();
    }

    /**
     * Sets the players based on the game mode
     * 
     * @return a list of players
     */
    public List<Player> setPlayers() {

        return switch (config.getMode()) {
            // return list of local players
            // p1 & p2 = LocalPlayer or BotPlayer
            case LOCAL -> setLocalPlayers(p1Type, p2Type);
            // return list of online players
            // p1 = LocalPlayer or BotPlayer
            // p2 = OnlinePlayer or BotPlayer
            case ONLINE -> setOnlinePlayers(p1Type, p2Type);
            case TOURNAMENT -> throw new UnsupportedOperationException("Unimplemented case: " + config.getMode());
            default -> throw new IllegalArgumentException("Unexpected value: " + config.getMode());
        };
    }

    /**
     * TODO: something else for long switch statement
     * Sets the local players based on the game mode
     * 
     * @param p1Type the type of player 1
     * @param p2Type the type of player 2
     * 
     * @return a list of players
     */
    private List<Player> setLocalPlayers(PlayerType p1Type, PlayerType p2Type) {

        switch (p1Type) {
            case HUMAN -> {
                LocalPlayer p1 = new LocalPlayer(playerInput);
                players.add(p1);
            }
            case BOT ->  {
                BotPlayer p1 = new BotPlayer();
                players.add(p1);
            }
        }

        switch (p2Type) {
            case HUMAN -> {
                LocalPlayer p2 = new LocalPlayer(playerInput);
                players.add(p2);
            }
            case BOT ->  {
                BotPlayer p2 = new BotPlayer();
                players.add(p2);
            }
        }
        return players;

    }

    /**
     * TODO: something else for long switch statement
     * Sets the online players based on the game mode
     * 
     * @param p1Type the type of player 1
     * @param p2Type the type of player 2
     * 
     * @return a list of players
     */
    private List<Player> setOnlinePlayers (PlayerType p1Type, PlayerType p2Type) {
        switch (p1Type) {
            case HUMAN -> {
                LocalPlayer p1 = new LocalPlayer(playerInput);
                players.add(p1);
            }
            case BOT ->  {
                BotPlayer p1 = new BotPlayer();
                players.add(p1);
            }
        }

        switch (p2Type) {
            case HUMAN -> {
                OnlinePlayer p2 = new OnlinePlayer(playerInput);
                players.add(p2);
            }
            case BOT ->  {
                BotPlayer p2 = new BotPlayer();
                players.add(p2);
            }
        }
        return players;
    }

    /**
     * TODO: at the player
     * Gets the input for a player
     * 
     * @return the player input
     */
    public PlayerInput getMoveInput() {
        return playerInput;
    }
}