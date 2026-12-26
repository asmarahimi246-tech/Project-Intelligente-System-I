package app.ui.commands;

import app.ui.DisplayManager;

/**
 * A command to go back
 */
public class BackCmd implements Command{
    private final DisplayManager display;
    public BackCmd(DisplayManager display) {
        this.display = display;
    }

    @Override
    public void execute() {
        display.goBack();
    }
}