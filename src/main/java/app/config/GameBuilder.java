package app.config;

import app.games.common.game.Game;
import app.games.common.game.GameController;
import app.games.common.game.GameModel;
import app.games.common.game.GameView;
import app.games.common.move.PlayerInput;
import app.games.common.player.Player;
import app.games.reversi.ReversiController;
import app.games.reversi.ReversiModel;
import app.games.reversi.ReversiView;
import app.games.tictactoe.TicTacToeController;
import app.games.tictactoe.TicTacToeModel;
import app.games.tictactoe.TicTacToeView;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;


import java.util.List;


public class GameBuilder {
    private final GameConfig config;
    private final List<Player> players;
    private final PlayerInput playerInput;

    public GameBuilder(GameConfig config,
                       List<Player> players,
                       PlayerInput playerInput) {
        this.config = config;
        this.players = players;
        this.playerInput = playerInput;
    }

    /**
     * Make a GameController of the given GameType
     * @return a new GameController
     */
    @Contract(" -> new")
    public @NotNull Game buildGame() {
        GameModel model;
        GameView view;
        GameController controller;

        switch (config.getType()) {
            case TIC_TAC_TOE -> {
                model = new TicTacToeModel();
                view = new TicTacToeView();

                controller = new TicTacToeController(model, view);
            }
            case REVERSI -> {
                model = new ReversiModel();
                view = new ReversiView();

                controller = new ReversiController(model, view);
            }
            // new games go here
            default -> throw new IllegalArgumentException("Unsupported game type");
        }

        return new Game(controller, players);
    }
}