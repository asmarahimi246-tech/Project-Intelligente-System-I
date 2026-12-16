package app.ui.commands;

import app.config.GameSetup;
import app.config.options.PlayerType;
import app.ui.DisplayManager;
import app.ui.pages.ModePage;

public class SetPlayer2Cmd implements Command {
    private final GameSetup setup;
    private final PlayerType player2;
    private final DisplayManager display;

    public SetPlayer2Cmd(GameSetup setup,
                         PlayerType player2,
                         DisplayManager display) {
        this.setup = setup;
        this.player2 = player2;
        this.display = display;
    }

    @Override
    public void execute() {
        setup.setP2Type(player2);
        display.setCurrentPage(new ModePage(display.getUI(), setup, display));
    }
}