package test.ui.commands;


import test.config.GameSetup;
import test.ui.DisplayManager;
import test.ui.pages.GameSelectPage;

public class StartCmd implements Command {
    private final DisplayManager display;
    private final GameSetup setup;

    public StartCmd(DisplayManager display) {
        this.display = display;
        this.setup = new GameSetup();
    }

    @Override
    public void execute() {
        display.setCurrentPage(new GameSelectPage(display.getUI(), setup, display));
    }
}