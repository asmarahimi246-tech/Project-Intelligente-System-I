package app.ui.commands;

import app.ui.DisplayManager;

/**
 * A command to go to the main menu
 */
public class ToMainMenuCmd implements Command {
    private final DisplayManager display;

    /**
     * Makes a command to go to the main menu
     * 
     * @param display the display manager
     */
    public ToMainMenuCmd(DisplayManager display) {
        this.display = display;
    }

    @Override
    public void execute() {
        display.returnToMainMenu();
    }
}