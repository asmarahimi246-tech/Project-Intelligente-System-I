package app.ui.commands;

import app.config.GameConfig;
import app.config.GameSetup;
import app.config.options.GameMode;
import app.ui.DisplayManager;
import app.ui.pages.ConfirmSetupPage;

public class SetModeCmd implements Command {
    private final GameSetup setup;
    private final GameMode mode;
    private final DisplayManager display;

    public SetModeCmd(
            GameSetup setup,
            GameMode mode,
            DisplayManager display) {

        this.setup = setup;
        this.mode = mode;
        this.display = display;
    }

    @Override
    public void execute() {
        setup.setMode(mode);
        GameConfig config = setup.build();
        display.setCurrentPage(
                new ConfirmSetupPage(display.getUI(),
                        config, setup, display)
        );
    }
}