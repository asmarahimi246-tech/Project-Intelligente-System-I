package app.ui.commands;


import app.config.GameSetup;
import app.ui.DisplayManager;
import app.ui.pages.GameSelectPage;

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