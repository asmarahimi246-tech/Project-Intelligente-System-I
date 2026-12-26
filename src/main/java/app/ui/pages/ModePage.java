package app.ui.pages;

import app.config.GameSetup;
import app.config.options.GameMode;
import app.ui.DisplayManager;
import app.ui.UI;
import app.ui.commands.MenuOption;
import app.ui.commands.SetModeCmd;

import java.util.function.Consumer;

import javax.swing.JPanel;

/**
 * The page to set the game mode
 */
public class ModePage extends Page {
    private final GameSetup setup;
    private final DisplayManager display;

    /**
     * Makes a page to set the game mode
     * 
     * @param ui the ui type
     * @param setup the game setup
     * @param display the display manager
     */
    public ModePage(
            UI ui,
            GameSetup setup,
            DisplayManager display) {

        super(ui);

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
        System.out.println("\n== Select Game Mode ==\n");
        System.out.println("[1] Local");
        System.out.println("[2] Remote");

        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        String input = ui.getInput();

        return switch (input) {
            case "1" -> MenuOption.LOCAL;
            case "2" -> MenuOption.REMOTE;
            default -> MenuOption.INVALID;
        };
    }

    /**
     * Registers extra commands for setting the game mode
     */
    private void registerCommands() {
        addCommand(MenuOption.LOCAL,
                new SetModeCmd(setup, GameMode.LOCAL, display));
        addCommand(MenuOption.REMOTE,
                new SetModeCmd(setup, GameMode.ONLINE, display));
    }
}