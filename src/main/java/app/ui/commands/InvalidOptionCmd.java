package app.ui.commands;

import app.ui.DisplayManager;

/**
 * A command that does something after receiving an invalid option
 */
public class InvalidOptionCmd implements Command {
    private final DisplayManager display;

    /**
     * Makes a command that does something after receiving an invalid option
     * 
     * @param display the display manager
     */
    public InvalidOptionCmd(DisplayManager display) {
        this.display = display;
    }

    @Override
    public void execute() {
        System.out.println("Invalid menu option!");
        display.refresh();
    }
}