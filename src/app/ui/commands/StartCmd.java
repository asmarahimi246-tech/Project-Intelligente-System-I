package app.ui.commands;


import app.config.GameSetup;
import app.ui.DisplayManager;
import app.ui.pages.GameSelectPage;

/**
 * A command to start building the game
 */
public class StartCmd implements Command {
    private final DisplayManager display;
    private final GameSetup setup;

    /**
     * Makes a command to start building the game
     * 
     * @param display the display manager
     */
    public StartCmd(DisplayManager display) {
        this.display = display;
        this.setup = new GameSetup();
    }

    @Override
    public void execute() {
        display.setCurrentPage(new GameSelectPage(display.getUI(), setup, display));
    }
}