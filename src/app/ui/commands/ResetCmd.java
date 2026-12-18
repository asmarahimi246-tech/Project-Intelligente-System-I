package app.ui.commands;

import app.config.GameSetup;
import app.ui.DisplayManager;

/**
 * Resets the game setup
 */
public class ResetCmd implements Command {
    private final DisplayManager display;
    private final GameSetup setup;

    /**
     * Makes a command that resets the game setup
     * 
     * @param setup the setup for a game
     * @param display the display manager
     */
    public ResetCmd(GameSetup setup,
                    DisplayManager display) {
        this.setup = setup;
        this.display = display;
    }

    @Override
    public void execute() {
        setup.reset();
        display.returnToMainMenu();
    }
}