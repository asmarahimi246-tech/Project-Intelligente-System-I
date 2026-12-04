package test.ui.commands;

import test.config.GameConfig;
import test.ui.DisplayManager;
import test.ui.pages.GamePage;

public class ConfirmCmd implements Command {
    private final DisplayManager display;
    private final GameConfig config;

    public ConfirmCmd(GameConfig config,
                      DisplayManager display) {
        this.config = config;
        this.display = display;
    }

    @Override
    public void execute() {
        display.setCurrentPage(
                new GamePage(display.getUI(), config, display));
    }
}