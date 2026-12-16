package app.config;

import app.config.options.PlayerType;
import app.games.common.move.PlayerInput;
import app.games.common.player.BotPlayer;
import app.games.common.player.LocalPlayer;
import app.games.common.player.OnlinePlayer;
import app.games.common.player.Player;
import org.jetbrains.annotations.NotNull;

import java.util.LinkedList;
import java.util.List;

public class PlayerSetup {

    private PlayerInput playerInput = new PlayerInput();
    private final GameConfig config;
    private final PlayerType p1Type;
    private final PlayerType p2Type;
    private final List<Player> players = new LinkedList<>();

    public PlayerSetup(@NotNull GameConfig config) {
        this.config = config;
        p1Type = config.getP1Type();
        p2Type = config.getP2Type();
    }

    public List<Player> setPlayers() {

        return switch (config.getMode()) {
            // return list of local players
            // p1 & p2 = LocalPlayer or BotPlayer
            case LOCAL -> setLocalPlayers(p1Type, p2Type);
            // return list of online players
            // p1 = LocalPlayer or BotPlayer
            // p2 = OnlinePlayer or BotPlayer
            case ONLINE -> setOnlinePlayers(p1Type, p2Type);
        };
    }

    // Create local players
    private @NotNull List<Player> setLocalPlayers(@NotNull PlayerType p1Type,
                                                        PlayerType p2Type) {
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

    private @NotNull List<Player> setOnlinePlayers (@NotNull PlayerType p1Type,
                                                          PlayerType p2Type) {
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

    public PlayerInput getMoveInput() {
        return playerInput;
    }
}