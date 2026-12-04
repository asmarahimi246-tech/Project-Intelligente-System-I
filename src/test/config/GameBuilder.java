package test.config;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import test.games.common.game.Game;
import test.games.common.game.GameController;
import test.games.common.game.GameModel;
import test.games.common.game.GameView;
import test.games.common.player.Player;
import test.games.reversi.ReversiController;
import test.games.reversi.ReversiModel;
import test.games.reversi.ReversiView;
import test.games.tictactoe.TicTacToeController;
import test.games.tictactoe.TicTacToeModel;
import test.games.tictactoe.TicTacToeView;

import java.util.List;


public class GameBuilder {
    private GameConfig config;
    private List<Player> players;
    private GameController controller;

    public GameBuilder(GameConfig config,
                       List<Player> players) {
        this.config = config;
        this.players = players;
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
            // new app.games go here
            default -> throw new IllegalArgumentException("Unsupported game type");
        }

        return new Game(controller, players);
    }
}