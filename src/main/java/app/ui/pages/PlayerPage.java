package app.ui.pages;

import app.config.GameSetup;
import app.config.options.PlayerType;
import app.ui.DisplayManager;
import app.ui.OptionMenu;
import app.ui.UI;
import app.ui.commands.MenuOption;
import app.ui.commands.SetPlayer1Cmd;
import app.ui.commands.SetPlayer2Cmd;

import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * A page to set the plahers for the game
 */
public class PlayerPage extends Page {
    private final int playerNumber;
    private final GameSetup setup;
    private final DisplayManager display;

    /**
     * Makes a page to set the plahers for the game
     * 
     * @param ui the ui the page uses
     * @param playerNumber the number of the player to add
     * @param setup the setup of the game
     * @param display the display manager
     */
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
    public JPanel createGUI(Consumer<MenuOption> dispatch) {

        JButton humanBtn = new JButton("Human");
        JButton botBtn = new JButton("Bot");

        JButton[] buttons = {humanBtn, botBtn};

        OptionMenu menu = new OptionMenu(buttons,
                "Select Player " + playerNumber
        );

        humanBtn.addActionListener(e ->
                dispatch.accept(MenuOption.HUMAN)
        );

        botBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BOT)
        );

    return menu.getPanel();
    }

    @Override
    public void createCLI() {
        System.out.println("\n== Select Player " + playerNumber + " ==\n");
        System.out.println("[1] Human");
        System.out.println("[2] Bot");
        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {
        setChoice(ui.getInput());

        return switch (choice) {
            case "1" -> MenuOption.HUMAN;
            case "2" -> MenuOption.BOT;
            default -> MenuOption.INVALID;
        };
    }

    /**
     * Registers extra commands for setting the players
     */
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