package test.ui.commands;

import test.config.GameSetup;
import test.config.options.GameType;
import test.ui.DisplayManager;
import test.ui.pages.PlayerPage;

public class SetGameCmd implements Command {
    private final GameSetup setup;
    private final GameType type;
    private final DisplayManager display;


    public SetGameCmd(GameSetup setup,
                      GameType type,
                      DisplayManager display) {
        this.setup = setup;
        this.type = type;
        this.display = display;
    }


    @Override
    public void execute() {
        setup.setGameType(type);
        display.setCurrentPage(new PlayerPage(display.getUI(),
                                1, setup, display));
    }
}