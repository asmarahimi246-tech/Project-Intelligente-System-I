package app.ui.pages;

import app.config.GameConfig;
import app.config.GameSetup;
import app.ui.DisplayManager;
import app.ui.UI;
import app.ui.commands.ConfirmCmd;
import app.ui.commands.MenuOption;
import app.ui.commands.ResetCmd;

import javax.swing.JPanel;

import java.util.function.Consumer;

/**
 * A page to confirm the game setup
 */
public class ConfirmSetupPage extends Page{
    private final GameConfig config;
    private final GameSetup setup;
    private final DisplayManager display;

    /**
     * Makes a page to confirm the game setup
     * 
     * @param ui the ui type
     * @param config the config of the game
     * @param setup the setup of the game
     * @param display the display manager
     */
    public ConfirmSetupPage(UI ui,
                            GameConfig config,
                            GameSetup setup,
                            DisplayManager display) {
        super(ui);
        this.config = config;
        this.setup = setup;
        this.display = display;

        registerCommands();
    }

    @Override
    public JPanel createGUI(Consumer<MenuOption> dispatch) {
return null;
    }

    @Override
    public void createCLI() {
        System.out.println("\n== Confirm Game Setup ==\n");
        System.out.println("Chosen setup");
        System.out.println("[Game] " + config.getType());
        System.out.println("[Mode] " + config.getMode());
        System.out.println("[Player 1] " + config.getP1Type());
        System.out.println("[Player 2] " + config.getP2Type());
        System.out.print("Is this correct? [y/n]: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        String input = ui.getInput();

        if (input.equals("y")){
            return MenuOption.CONFIRM;
        } else if (input.equals("n")){
            return MenuOption.RESET;
        }
        return null;
    }

    /**
     * Registers extra commands
     */
    private void registerCommands() {
        addCommand(MenuOption.CONFIRM,
                new ConfirmCmd(config, display));
        addCommand(MenuOption.RESET,
                new ResetCmd(setup, display));
    }
}