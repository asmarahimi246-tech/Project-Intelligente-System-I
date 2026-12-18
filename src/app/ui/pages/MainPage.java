package app.ui.pages;


import app.ui.OptionMenu;
import app.ui.UI;
import app.ui.commands.MenuOption;

import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * The mainPage
 */
public class MainPage extends Page {
    public MainPage(UI ui) {
        super(ui);
    }

    @Override
    public JPanel createGUI(Consumer<MenuOption> dispatch) {

        JButton startBtn = new JButton("Start");

        JButton[] buttons = {startBtn};

        OptionMenu menu = new OptionMenu(buttons,
                "Main Menu"
        );

        startBtn.addActionListener(e ->
                dispatch.accept(MenuOption.START)
        );

        return menu.getPanel();
    }

    @Override
    public void createCLI() {

        System.out.println("\n== Main Menu ==\n");
        System.out.println("[p] Play a game");
        System.out.println("[x] Exit");

        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {

        setChoice(ui.getInput());

        return switch (choice) {
            case "p" -> MenuOption.START;
            case "x" -> MenuOption.EXIT;
            default -> MenuOption.INVALID;
        };
    }
}