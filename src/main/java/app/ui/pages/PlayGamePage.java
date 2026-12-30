package app.ui.pages;

import app.games.common.game.Game;
import app.games.common.game.GameView;

import app.games.common.move.*;
import app.games.common.player.Player;

import app.ui.DisplayManager;
import app.ui.gamedisplay.*;

import app.ui.types.*;

import app.ui.menus.MenuOption;
import app.ui.commands.SetMoveCmd;

import javax.swing.JPanel;
import java.util.function.Consumer;

import static app.games.common.game.GameState.*;

/**
 * A page to play the game on
 */
public class PlayGamePage extends Page {
    private final DisplayManager display;
    private GameDisplay gameDisplay;
    private Game game;
    private Thread gameThread;
    private PlayerInput playerInput;
    private GameView view;
    private boolean closed = false;

    /**
     * Makes a page to play the game on
     * 
     * @param ui the ui type
     * @param game the game
     * @param display the display manager
     * @param playerInput the player input
     */
    public PlayGamePage(UI ui,
                        Game game,
                        DisplayManager display,
                        PlayerInput playerInput) {
        super(ui);
        this.display = display;
        this.game = game;
        this.view = game.getView();
        this.playerInput = playerInput;

        if (ui instanceof CLI) {
            view.setDisplay(new CLIDisplay());
        }

        registerCommands();
    }

    /**
     * Starts the game
     */
    private void startGame() {

        if (game.getState() == READY) {

            gameThread = new Thread(game);
            gameThread.start();
        }
    }

    private void closeGame() {

        if (closed) {
            return;
        }

        closed = true;

        game.stop();

        if (gameThread != null) {
            gameThread.interrupt();
        }
    }

    private void checkGameThread() {

        if (gameThread != null && !gameThread.isAlive()) {
            closeGame();
        }
    }

    @Override
    public JPanel createGUI(Consumer<MenuOption> dispatch) {

        JPanel panel = new JPanel();

        // create board, labels, buttons etc

//        view.setDisplay(new GUIDisplay(/*insert components here*/));

        startGame();

        return panel;
    }

    @Override
    public void createCLI() {
        view.displayMessage("\n== " + game.getGameName() + " ==");
        startGame();

//        view.displayMessage("[m] Return to Main Menu");
//        view.displayMessage("[x] Exit");
//        view.displayMessage("\nEnter menu option or make a move");
//        view.displayMessage("Example move: move 2");
    }

    @Override
    public MenuOption getCLIMenuOption() {

        while (game.getState() == IN_PROGRESS) {

            input = input.trim();

            // Check for move input
            if (input.startsWith("move") ||
                    // w+ -> 1 or more letters
                    // s+ -> one or more whitespaces
                    // d+ -> one or more digits
                    input.matches("\\w+\\s+\\d+")) {

                String[] parts = input.split(" ");

                // if given input doesn't match the move input format, ask again.
                if (parts.length != 2 || !parts[0].equals("move")) {
                    System.out.println("Invalid move format. Try again. Example: move 2");
                    continue;
                }

                // submit move command
                try {
                    int tile = Integer.parseInt(parts[1]);
                    submitMove(tile);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Invalid move format. Try again. Example: move 2"
                    );
                }

                continue;
            }

            // Check for player name
            if (input.split(" ").length == 1) {
                // submit name command
                try {
                    submitName(input);
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid name format");
                }
                continue;
            }

            // normal menu options
            return switch (input) {
                case "m" -> MenuOption.MAIN;
                case "forfeit" -> MenuOption.FORFEIT;
                default -> MenuOption.INVALID;
            };
        }
    }

    /**
     * Submits a move
     * 
     * @param tile the tile of the move to submit
     */
    private void submitMove(int tile) {
        Move move = new Move(tile);

        SetMoveCmd command = new SetMoveCmd(playerInput);

        command.execute(move);
    }

    /**
     * Submits a name
     * 
     * @param name the name to set the player to
     */
    private void submitName(String name) {
        SetPlayerNameCmd command = new SetPlayerNameCmd(playerInput);

        command.execute(name);
    }

    /** 
     * Registers extra commands
     */
    private void registerCommands() {

//        addCommand(MenuOption.FORFEIT,
//                new ForfeitCmd());
    }

    @Override
    public void onExit() {

        closeGame();
    }

    /**
     * Sets the name of the players
     */


}