package app.ui.commands;

import app.config.GameSetup;
import app.config.options.PlayerType;
import app.ui.DisplayManager;
import app.ui.pages.PlayerPage;

/**
 * A command to set the first player
 */
public class SetPlayer1Cmd implements Command {
    private final GameSetup setup;
    private final PlayerType player1;
    private final DisplayManager display;

    /**
     * Makes a command to set the first player
     * 
     * @param setup the game setup
     * @param player1 the first player
     * @param display the display manager
     */
    public SetPlayer1Cmd(GameSetup setup,
                        PlayerType player1,
                        DisplayManager display) {
        this.setup = setup;
        this.player1 = player1;
        this.display = display;
    }

    @Override
    public void execute() {
        setup.setP1Type(player1);
        display.setCurrentPage(new PlayerPage(display.getUI(),
                                2, setup, display));
    }
}