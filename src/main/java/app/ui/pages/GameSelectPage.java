package app.ui.pages;

import app.config.GameSetup;
import app.config.options.GameType;
import app.ui.DisplayManager;
import app.ui.OptionMenu;
import app.ui.UI;
import app.ui.commands.MenuOption;
import app.ui.commands.SetGameCmd;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.util.function.Consumer;

/**
 * A page used to select a game
 */
public class GameSelectPage extends Page {
    private final GameSetup setup;
    private final DisplayManager display;

    /**
     * Makes a page used to select a game
     * 
     * @param ui the ui type
     * @param setup the game setup
     * @param display the display manager
     */
    public GameSelectPage(UI ui,
                          GameSetup setup,
                          DisplayManager display) {
        super(ui);
        this.setup = setup;
        this.display = display;

        registerCommands();
    }

    @Override
    public JPanel createGUI(Consumer<MenuOption> dispatch) {

        JButton tictactoeBtn = new JButton("Tic-Tac-Toe");
        JButton reversiBtn = new JButton("Reversi");

        JButton[] buttons = {tictactoeBtn, reversiBtn};

        OptionMenu menu = new OptionMenu(buttons, "Select Game");

        tictactoeBtn.addActionListener(e ->
                dispatch.accept(MenuOption.TIC_TAC_TOE)
        );

        reversiBtn.addActionListener(e ->
                dispatch.accept(MenuOption.REVERSI)
        );

    return menu.getPanel();
    }

    @Override
    public void createCLI() {
        System.out.println("\n== Select Game ==\n");
        System.out.println("[1] Tic-tac-toe");
        System.out.println("[2] Reversi");
        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {

        setChoice(ui.getInput());

        return switch (choice) {
            case "1" -> MenuOption.TIC_TAC_TOE;
            case "2" -> MenuOption.REVERSI;
            default -> MenuOption.INVALID;
        };
    }

    /**
     * Registers extra commands
     */
    private void registerCommands() {

        addCommand(MenuOption.TIC_TAC_TOE,
                new SetGameCmd(setup, GameType.TIC_TAC_TOE, display)
        );

        addCommand(MenuOption.REVERSI,
                new SetGameCmd(setup, GameType.REVERSI, display));
    }
}