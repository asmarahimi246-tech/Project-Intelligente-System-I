package test.ui.commands;

import test.config.GameSetup;
import test.ui.DisplayManager;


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