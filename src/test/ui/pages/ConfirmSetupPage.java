package test.ui.pages;

import test.config.GameConfig;
import test.config.GameSetup;
import test.ui.DisplayManager;
import test.ui.UI;
import test.ui.commands.ConfirmCmd;
import test.ui.commands.MenuOption;
import test.ui.commands.ResetCmd;

import javax.swing.*;
import java.util.function.Consumer;

public class ConfirmSetupPage extends Page{
    private final GameConfig config;
    private final GameSetup setup;
    private final DisplayManager display;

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
    public void createGUI(JPanel panel, Consumer<MenuOption> dispatch) {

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

    private void registerCommands() {
        addCommand(MenuOption.CONFIRM,
                new ConfirmCmd(config, display));
        addCommand(MenuOption.RESET,
                new ResetCmd(setup, display));
    }
}