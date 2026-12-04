package test.ui.pages;

import test.config.GameBuilder;
import test.config.GameConfig;
import test.config.PlayerSetup;
import test.games.common.game.Game;
import test.ui.DisplayManager;
import test.ui.UI;
import test.ui.commands.MenuOption;
import test.ui.commands.setMoveCmd;

import javax.swing.*;
import java.util.function.Consumer;

public class GamePage extends Page {
    private final GameConfig config;
    private final DisplayManager display;
    private final PlayerSetup playerSetup;
    private GameBuilder builder;
    private Game game;

    public GamePage(UI ui,
                    GameConfig config,
                    DisplayManager display) {
        super(ui);
        this.config = config;
        this.display = display;
        this.playerSetup = new PlayerSetup(config);
        this.builder = new GameBuilder(config, playerSetup.setPlayers());
        this.game = builder.buildGame();

        registerCommands();
    }

    @Override
    public void createGUI(JPanel panel, Consumer<MenuOption> dispatch) {

    }

    @Override
    public void createCLI() {
        System.out.println("\n== " + config.getType() + " ==\n");

        // TODO: do whole gameplay loop in this page
        game.play();
        System.out.println("[m] Return to app.Main Menu");
        System.out.println("[x] Exit");
        System.out.print("\nEnter menu option or make a move (e.g. 'move 2'): ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        String input = ui.getInput();
        String[] inputList = input.split(" ");

        return switch (inputList[0]) {
            case "move" -> MenuOption.MOVE;
            case "forfeit" -> MenuOption.FORFEIT;
            case "m" -> MenuOption.MAIN;
            default -> MenuOption.INVALID;
        };
    }

    private void registerCommands() {
        addCommand(MenuOption.MOVE,
                new setMoveCmd(config, display));
    }
}