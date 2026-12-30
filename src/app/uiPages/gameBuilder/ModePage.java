package app.uiPages.gameBuilder;

import java.util.ArrayList;
import java.util.Scanner;

import app.games.framework.game.Game;
import app.games.framework.game.GameBuilder;
import app.games.framework.game.GameMode;
import app.uiPages.BasePage;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.uiPages.context.widgets.Button;
import app.uiPages.context.widgets.OptionMenu;
import app.util.ScannerSingleton;
import app.util.cliInputFields.CLIIntegerField;
import app.network.Client;
import app.network.Session;

/**
 * ModePage
 * 
 * This page allows users to choose a game mode
 * 
 * @param <G> is the game class
 * @param <B> is the builder class
 * 
 * The way you make this page is simmilar to making an arraylist
 * making an arraylist with Strings
 * ArrayList &lt; String &gt; strings = new ArrayList &lt; String &gt; ();
 * 
 * example for tic tac toe
 * G = TicTacToeGame
 * B = TicTacToeBuilder
 * 
 * in code:
 * TicTacToeBuilder builder = new TicTacToeBuilder();
 * Page page = new ModePage &lt; TicTacToeGame,TicTacToeBuilder &gt; (builder);
 * 
 * Sources:
 * SwingWorker: https://www.geeksforgeeks.org/java/swingworker-in-java/
 *       Use: To make sure the UI stays interactive while waiting for a slow task to complete
 */
public class ModePage<G extends Game, B extends GameBuilder<G, B>> extends Page {
    private final B builder;

    @Override
    public String toString() {
        String toReturn = "mode page";
        return toReturn;
    }

    /**
     * Constructor needs builder to save choosen variables
     * 
     * @param builder the builder
     */
    public ModePage(B builder) {
        this.builder = builder;
    }

    @Override
    public void open() {
        super.open();
    }

    /**
     * Continues to the player page
     */
    private void continueToPlayerPage() {
        // G is the game class, B is the builder class
        // example for tic tac toe
        // G = TicTacToeGame
        // B = TicTacToeBuilder
        Page page = new BasePage(new PlayerPage<G,B>(builder));
        PageManager manager = PageManager.getInstance();
        manager.setCurrentPage(page);
    }

    @Override
    public void createSwingUi() {
        ArrayList<Button> options = new ArrayList<>();
        Client client = Session.client();

        if (client != null && client.connected()) {
            Button onlineButton = new Button(event -> {
                Page page = new BasePage(new LobbyPage<>(builder, client));
                PageManager.getInstance().setCurrentPage(page);
            }, "Online game");
            options.add(onlineButton);

            Button tournamentButton = new Button(event -> {
                builder.setMode(GameMode.TOURNAMENT);
                continueToPlayerPage();
            }, "Tournament mode");
            options.add(tournamentButton);
        } else {
            Button offlineButton = new Button(event -> {
                builder.setMode(GameMode.LOCAL);
                continueToPlayerPage();
            }, "Offline game");
            options.add(offlineButton);
        }

        // make menu
        OptionMenu menu = new OptionMenu(options, "=== " + builder.toString() + ": Mode Selection ===");
        add(menu);
    }

    @Override
    public void createCLI() {
        // print
        System.out.println("=== " + builder.toString() + ": Mode Selection ===");
        System.out.println("1. Local game");
        System.out.println("2. Online game");
        System.out.println("3. Tournament game");
        System.out.print("Enter your choice: ");

        // get input
        Scanner scanner = ScannerSingleton.getInstance();
        CLIIntegerField field = new CLIIntegerField.Builder(scanner, "Something went wrong.")
            .max(3)
            .min(1)
            .build();
        int choice = field.getInput();

        // process input
        GameMode gameMode = null;
        switch (choice) {
            case 1:
                gameMode = GameMode.LOCAL;
                break;
            case 2:
                gameMode = GameMode.ONLINE;
                break;
            case 3:
                gameMode = GameMode.TOURNAMENT;
                break;
            default:
                PageManager manager = PageManager.getInstance();
                manager.setCurrentPage(this);
                return;
        }

        builder.setMode(gameMode);
        continueToPlayerPage();
    }

    @Override
    public void close() {
        // close the builder
        // builder.close();
    }
}