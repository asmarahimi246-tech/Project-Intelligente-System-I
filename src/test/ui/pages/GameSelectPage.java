package test.ui.pages;

import test.config.GameSetup;
import test.config.options.GameType;
import test.ui.DisplayManager;
import test.ui.OptionMenu;
import test.ui.UI;
import test.ui.commands.MenuOption;
import test.ui.commands.SetGameCmd;

import javax.swing.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class GameSelectPage extends Page {
    private final GameSetup setup;
    private final DisplayManager display;

    public GameSelectPage(UI ui,
                          GameSetup setup,
                          DisplayManager display) {
        super(ui);
        this.setup = setup;
        this.display = display;

        registerCommands();
    }

    @Override
    public void createGUI(JPanel panel,
                          Consumer<MenuOption> dispatch) {

        JButton backBtn = new JButton("Back");
        JButton tictactoeBtn = new JButton("Tic-Tac-Toe");
        JButton reversiBtn = new JButton("Reversi");

        ArrayList<JButton> buttons = new ArrayList<>();
        buttons.add(backBtn);
        buttons.add(tictactoeBtn);
        buttons.add(reversiBtn);

        OptionMenu menu = new OptionMenu(buttons, "Select Game");

        backBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BACK)
        );

        tictactoeBtn.addActionListener(e ->
                dispatch.accept(MenuOption.TIC_TAC_TOE)
        );

        reversiBtn.addActionListener(e ->
                dispatch.accept(MenuOption.REVERSI)
        );

    }

    @Override
    public void createCLI() {
        System.out.println("\n== Select Game ==\n");
        System.out.println("[1] Tic-tac-toe");
        System.out.println("[2] Reversi");
        System.out.println("[b] Back");
        System.out.println("[m] Return to Main Menu");
        System.out.println("[x] Exit app");
        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {

        setChoice(ui.getInput());

        return switch (choice) {
            case "1" -> MenuOption.TIC_TAC_TOE;
            case "2" -> MenuOption.REVERSI;
            case "b" -> MenuOption.BACK;
            case "m" -> MenuOption.MAIN;
            case "x" -> MenuOption.EXIT;
            default -> MenuOption.INVALID;
        };
    }

    private void registerCommands() {

        addCommand(MenuOption.TIC_TAC_TOE,
                new SetGameCmd(setup, GameType.TIC_TAC_TOE, display)
        );

        addCommand(MenuOption.REVERSI,
                new SetGameCmd(setup, GameType.REVERSI, display));
    }
}