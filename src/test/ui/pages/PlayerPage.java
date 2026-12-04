package test.ui.pages;

import test.config.GameSetup;
import test.config.options.PlayerType;
import test.ui.DisplayManager;
import test.ui.OptionMenu;
import test.ui.UI;
import test.ui.commands.MenuOption;
import test.ui.commands.SetPlayer1Cmd;
import test.ui.commands.SetPlayer2Cmd;

import javax.swing.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class PlayerPage extends Page {
    private final int playerNumber;
    private final GameSetup setup;
    private final DisplayManager display;

    public PlayerPage(
            UI ui,
            int playerNumber,
            GameSetup setup,
            DisplayManager display) {

        super(ui);

        this.playerNumber = playerNumber;
        this.setup = setup;
        this.display = display;

        registerCommands();
    }

    @Override
    public void createGUI(JPanel panel,
                          Consumer<MenuOption> dispatch) {

        JButton backBtn = new JButton("Back");
        JButton toMainBtn = new JButton("To app.Main Menu");
        JButton humanBtn = new JButton("Human");
        JButton botBtn = new JButton("Bot");

        ArrayList<JButton> buttons = new ArrayList<>();
        buttons.add(backBtn);
        buttons.add(toMainBtn);
        buttons.add(humanBtn);
        buttons.add(botBtn);

        OptionMenu menu = new OptionMenu(buttons,
                "Select Player " + playerNumber
        );

        backBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BACK)
        );

        toMainBtn.addActionListener(e ->
                dispatch.accept(MenuOption.MAIN)
        );

        humanBtn.addActionListener(e ->
                dispatch.accept(MenuOption.HUMAN)
        );

        botBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BOT)
        );

    }

    @Override
    public void createCLI() {
        System.out.println("\n== Select Player " + playerNumber + " ==\n");
        System.out.println("[1] Human");
        System.out.println("[2] Bot");
        System.out.println("[b] Back");
        System.out.println("[m] Return to app.Main Menu");
        System.out.println("[x] Exit");
        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        setChoice(ui.getInput());

        return switch (choice) {
            case "1" -> MenuOption.HUMAN;
            case "2" -> MenuOption.BOT;
            case "b" -> MenuOption.BACK;
            case "m" -> MenuOption.MAIN;
            case "x" -> MenuOption.EXIT;
            default -> MenuOption.INVALID;
        };
    }

    private void registerCommands() {

        if (playerNumber == 1) {
            addCommand(MenuOption.HUMAN,
                    new SetPlayer1Cmd(
                            setup,
                            PlayerType.HUMAN,
                            display));

            addCommand(MenuOption.BOT,
                    new SetPlayer1Cmd(
                            setup,
                            PlayerType.BOT,
                            display));

        } else {
            addCommand(MenuOption.HUMAN,
                    new SetPlayer2Cmd(
                            setup,
                            PlayerType.HUMAN,
                            display));

            addCommand(MenuOption.BOT,
                    new SetPlayer2Cmd(
                            setup,
                            PlayerType.BOT,
                            display));
        }
    }
}

// how to use
// new PlayerPage(app.ui, 1, setup, display);
// new PlayerPage(app.ui, 2, setup, display);