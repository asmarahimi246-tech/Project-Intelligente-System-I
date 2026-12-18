package app.ui.commands;

import app.config.GameSetup;
import app.config.options.GameType;
import app.ui.DisplayManager;
import app.ui.pages.PlayerPage;

/**
 * A command to set the game
 */
public class SetGameCmd implements Command {
    private final GameSetup setup;
    private final GameType type;
    private final DisplayManager display;

    /**
     * Makes a command to set the game
     * 
     * @param setup the game setup
     * @param type the type to set the game too
     * @param display the display manager
     */
    public SetGameCmd(GameSetup setup,
                      GameType type,
                      DisplayManager display) {
        this.setup = setup;
        this.type = type;
        this.display = display;
    }


    @Override
    public void execute() {
        setup.setGameType(type);
        display.setCurrentPage(new PlayerPage(display.getUI(),
                                1, setup, display));
    }
}