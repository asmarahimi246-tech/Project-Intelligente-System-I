package app.uiPages;

import java.util.ArrayList;
import java.util.Scanner;

import app.App;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.uiPages.context.widgets.Button;
import app.uiPages.context.widgets.OptionMenu;
import app.uiPages.gameBuilder.GameSelectionPage;
import app.util.Config;
import app.util.ScannerSingleton;
import app.util.cliInputFields.CLIIntegerField;
import app.network.Session;

/**
 * MainPage
 * 
 * The main menu
 */
public class MainPage extends Page {
    @Override
    public String toString() {
        String toReturn = "main page";
        return toReturn;
    }

    @Override
    public void createSwingUi() {
        setBackground(Config.BACKGROUND_COLOR);
        ArrayList<Button> options = new ArrayList<Button>();
        PageManager manager = PageManager.getInstance();

        // Game selection
        Button gameBuilderButton = new Button(event -> {
            Page gameBuilder = new BasePage(new GameSelectionPage());

            manager.setCurrentPage(gameBuilder);
        }, "Game Selection");

        options.add(gameBuilderButton);

        // Return to login page
        // Logout
        if (Session.online()) {
            Button logoutButton = new Button(event -> {
                Session.logout();
                manager.setCurrentPage(new LoginPage());
            }, "Logout");
            options.add(logoutButton);

        } else {
            Button loginButton = new Button(event -> {
                manager.setCurrentPage(new LoginPage());
            }, "Back to login");
            options.add(loginButton);
        }

        // Exit application
        Button exitButton = new Button(event -> {
            App.close();
        }, "Exit");

        options.add(exitButton);

        // Menu title
        String title = "Main Menu";

        if (Session.online() && !Session.expired()) {
            title = "Online as " + Session.client().getName();
        }

        OptionMenu menu = new OptionMenu(options, title);
        add(menu);
    }

    @Override
    public void createCLI() {
        // print
        System.out.println("=== Main Menu ===");
        System.out.println("1. Play Game");
        System.out.println("2. Exit application");
        System.out.print("Enter your choice: ");

        // get input
        Scanner scanner = ScannerSingleton.getInstance();
        CLIIntegerField field = new CLIIntegerField.Builder(scanner, "Something went wrong.")
            .max(2)
            .min(1)
            .defaultInput(-1)
            .build();
        int choice = field.getInput();

        // procces input
        PageManager manager = PageManager.getInstance();
        switch (choice) {
            case 1:
                Page gameBuilder = new BasePage(new GameSelectionPage());
                manager.setCurrentPage(gameBuilder);
                break;

            case 2:
                App.close();
                break;
        
            default:
                manager.setCurrentPage(this);
                return;
        }
    }
}