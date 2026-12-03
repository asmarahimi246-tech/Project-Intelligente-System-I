package app.uiPages.gameBuilder;

import java.util.ArrayList;
import java.util.Scanner;

import app.games.reversi.ReversiBuilder;
import app.games.reversi.ReversiGame;
import app.games.tictactoe.TicTacToeBuilder;
import app.games.tictactoe.TicTacToeGame;
import app.uiPages.BasePage;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.uiPages.context.widgets.Button;
import app.uiPages.context.widgets.OptionMenu;
import app.util.ScannerSingleton;
import app.util.cliInputFields.CLIIntegerField;

/**
 * GameSelectionPage
 * 
 * An entry point for the game builder
 * 
 * Contains the ui for selecting a game
 * 
 * Everything from the game builder in seperate page
 * 
 * start
 * 1. game select
 * 2. game modes (local, online, tournament)
 * 3. player (options received from game)
 * 4. build and run game
 */
public class GameSelectionPage extends Page {
    @Override
    public String toString() {
        String toReturn = "game selection page";
        return toReturn;
    }

    @Override
    public void createSwingUi() {
        ArrayList<Button> options = new ArrayList<Button>();

        PageManager manager = PageManager.getInstance();

        // Tic Tac Toe
        TicTacToeBuilder builder = new TicTacToeBuilder();
        Page modePage = new BasePage(
                new ModePage<TicTacToeGame, TicTacToeBuilder>(builder)
        );

        Button modeButton = new Button(
                event -> manager.setCurrentPage(modePage),
                "Tic Tac Toe"
        );

        options.add(modeButton);

        // Reversi
        ReversiBuilder reversiBuilder = new ReversiBuilder();
        Page reversiModePage = new BasePage(
                new ModePage<ReversiGame, ReversiBuilder>(reversiBuilder)
        );

        Button reversiButton = new Button(
                event -> manager.setCurrentPage(reversiModePage),
                "Reversi"
        );

        options.add(reversiButton);

        // Menu
        OptionMenu menu = new OptionMenu(options, "=== Game Selection ===");
        add(menu);
    }

    @Override
    public void createCLI() {
        // print
        System.out.println("=== Game Selection ===");
        System.out.println("1. Tic Tac Toe");
        System.out.println("2. Reversi");
        System.out.print("Enter your choice: ");

        // get input
        Scanner scanner = ScannerSingleton.getInstance();
        CLIIntegerField field = new CLIIntegerField.Builder(scanner, "Something went wrong.")
            .max(2)
            .min(1)
            .build();
        int choice = field.getInput();

        // process input
        Page page = null;
        switch (choice) {
            case 1:
                // start building a tic tac toe game
                TicTacToeBuilder builder = new TicTacToeBuilder();
                
                page = new BasePage(new ModePage<TicTacToeGame,TicTacToeBuilder>(builder));
                break;
            case 2:
                // start building a reversi game
                ReversiBuilder reversiBuilder = new ReversiBuilder();
                page = new BasePage(new ModePage<ReversiGame, ReversiBuilder>(reversiBuilder));
                break;
        
            default:
                PageManager manager = PageManager.getInstance();
                manager.setCurrentPage(this);
                return;
        }

        PageManager manager = PageManager.getInstance();
        manager.setCurrentPage(page);
    }
}
