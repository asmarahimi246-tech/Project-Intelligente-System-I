package app.ui.commands;

import app.config.GameBuilder;
import app.config.GameConfig;
import app.config.PlayerSetup;
import app.games.common.game.Game;
import app.games.common.move.PlayerInput;
import app.ui.DisplayManager;
import app.ui.pages.GamePage;

public class ConfirmCmd implements Command {
    private final DisplayManager display;
    private final GameConfig config;
    private PlayerSetup playerSetup;
    private GameBuilder builder;
    private Game game;
    private PlayerInput playerInput;

    public ConfirmCmd(GameConfig config,
                      DisplayManager display) {
        this.config = config;
        this.display = display;
        this.playerSetup = new PlayerSetup(config);
        this.playerInput = playerSetup.getMoveInput();
        this.builder = new GameBuilder(config, playerSetup.setPlayers(), playerInput);
        this.game = builder.buildGame();
    }

    @Override
    public void execute() {
        display.setCurrentPage(
                new GamePage(display.getUI(), game, display, playerInput));
    }
}