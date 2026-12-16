package app.ui.commands;

import app.config.GameSetup;
import app.ui.DisplayManager;


public class ResetCmd implements Command {
    private final DisplayManager display;
    private final GameSetup setup;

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