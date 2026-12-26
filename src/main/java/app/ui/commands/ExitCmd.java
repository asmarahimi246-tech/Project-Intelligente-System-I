package app.ui.commands;

import app.ui.DisplayManager;

/**
 * A command to exit the aplication
 */
public class ExitCmd implements Command {

    private final DisplayManager display;

    /**
     * Makes a command to exit the application
     * 
     * @param display the display to exit
     */
    public ExitCmd(DisplayManager display) {
        this.display = display;
    }

    @Override
    public void execute() {
        display.stop();
    }
}