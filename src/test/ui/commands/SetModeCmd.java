package test.ui.commands;

import test.config.GameConfig;
import test.config.GameSetup;
import test.config.options.GameMode;
import test.ui.DisplayManager;
import test.ui.pages.ConfirmSetupPage;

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