package test.ui.pages;

import test.config.GameSetup;
import test.config.options.GameMode;
import test.ui.DisplayManager;
import test.ui.UI;
import test.ui.commands.MenuOption;
import test.ui.commands.SetModeCmd;

import javax.swing.*;
import java.util.function.Consumer;

public class ModePage extends Page {
    private final GameSetup setup;
    private final DisplayManager display;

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
    public void createGUI(JPanel panel, Consumer<MenuOption> dispatch) {

    }

    @Override
    public void createCLI() {
        System.out.println("\n== Select Game Mode ==\n");
        System.out.println("[1] Local");
        System.out.println("[2] Remote");
        System.out.println("[b] Back");
        System.out.println("[m] Return to app.Main Menu");
        System.out.println("[x] Exit");
        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        String input = ui.getInput();

        return switch (input) {
            case "1" -> MenuOption.LOCAL;
            case "2" -> MenuOption.REMOTE;
            case "b" -> MenuOption.BACK;
            case "m" -> MenuOption.MAIN;
            case "x" -> MenuOption.EXIT;
            default -> MenuOption.INVALID;
        };
    }

    private void registerCommands() {
        addCommand(MenuOption.LOCAL,
                new SetModeCmd(setup, GameMode.LOCAL, display));
        addCommand(MenuOption.REMOTE,
                new SetModeCmd(setup, GameMode.ONLINE, display));
    }
}