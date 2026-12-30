package app.ui;

import app.ui.commands.*;
import app.ui.menus.*;

import app.ui.pages.MainPage;
import app.ui.pages.Page;
import app.ui.types.*;

import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * A displayManager
 */
public class DisplayManager {
    private final Map<MenuOption, Command> globalCommands =
            new EnumMap<>(MenuOption.class);

    private final UI ui;

    private JPanel mainPanel;
    private MainFrame mainFrame;

    private Page currentPage;
    private final LinkedList<Page> pageHistory = new LinkedList<>();

    private boolean running = true;

    /**
     * Makes a displayManager for a specific UI type
     * 
     * @param uiType the UI type
     */
    public DisplayManager(UiOption uiType) {

        switch (uiType) {
            case CLI -> this.ui = new CLI();
            case GUI -> this.ui = new GUI();
            default -> throw new IllegalArgumentException(
                    "Invalid UI type"
            );
        }

        registerGlobalCmds();

        currentPage = new MainPage(ui);
        pageHistory.addLast(currentPage);

        if (ui instanceof GUI) {
            mainFrame = new MainFrame();
            mainPanel = mainFrame.getMainPanel();

            renderCurrentPage();

            mainFrame.show();
        }
    }

    /**
     * Registets global commands
     */
    private void registerGlobalCmds() {

        globalCommands.put(
                MenuOption.BACK,
                new BackCmd(this)
        );

        globalCommands.put(
            MenuOption.MAIN,
            new ToMainMenuCmd(this)
        );

        globalCommands.put(
                MenuOption.EXIT,
                new ExitCmd(this)
        );

        globalCommands.put(
                MenuOption.START,
                new StartCmd(this)
        );

    globalCommands.put(
            MenuOption.INVALID,
            new InvalidOptionCmd(this)
    );
    }

    /**
     * The entry point of the application
     */
    public void run() {

        if (ui instanceof CLI) {
            runCLI();
        } else {
            renderCurrentPage();
        }
    }

    /**
     * Runs the application with CLI
     */
    private void runCLI() {

        while (running) {

            if (!currentPage.getClass().equals(MainPage.class)) {
                GlobalMenu.createCLI();
            }

            currentPage.createCLI();

            String input = ui.getInput();

            MenuOption globalOption = getGlobalOption(input);

            if (globalOption != null) {
                dispatch(globalOption);
            } else {
                // Let the current page handle its own input
                dispatch(currentPage.getCLIMenuOption(input));
            }
        }
    }

    /**
     * Renders the current page
     */
    private void renderCurrentPage() {

        if (!running) {
            return;
        }

        if (ui instanceof GUI) {

            if (!SwingUtilities.isEventDispatchThread()) {
                SwingUtilities.invokeLater(this::renderCurrentPage);
                return;
            }

            mainPanel = currentPage.createGUI(this::dispatch);

            JPanel navPanel = null;

            if (!currentPage.getClass().equals(MainPage.class)) {
                navPanel = GlobalMenu.createGUI(this::dispatch);
            }

            mainFrame.setContentPanel(mainPanel, navPanel);
        }
    }

    /**
     * Executes a selected menu option
     *
     * @param option the selected option
     */
    public void dispatch(MenuOption option) {

        if (ui instanceof GUI &&
                !SwingUtilities.isEventDispatchThread()) {

            SwingUtilities.invokeLater(() -> dispatch(option));
            return;
        }

        Command command = globalCommands.get(option);

        if (command != null) {
            command.execute();
        } else {
            currentPage.executeCommand(option);
        }

        if (ui instanceof GUI) {
            renderCurrentPage();
        }
    }

    /**
     * Sets the current page
     * 
     * @param page the page to set
     */
    public void setCurrentPage(Page page) {

        currentPage.onExit();

        pageHistory.addLast(page);
        currentPage = page;

        if (ui instanceof GUI) {
            page.onEnter(this::dispatch);
        }

        renderCurrentPage();
    }

    /**
     * Goes back a page
     */
    public void goBack() {

        if (pageHistory.size() <= 1) {
            return;
        }

        currentPage.onExit();

        pageHistory.removeLast();
        currentPage = pageHistory.getLast();

        renderCurrentPage();
    }

    /**
     * Refreshes the page
     */
    public void refresh() {

        if (!pageHistory.isEmpty()) {
            currentPage = pageHistory.getLast();
            renderCurrentPage();
        }
    }

    /**
     * Returns to the main page
     */
    public void returnToMainMenu() {

        currentPage.onExit();

        Page mainPage = new MainPage(ui);

        pageHistory.clear();
        pageHistory.addLast(mainPage);

        currentPage = mainPage;

        renderCurrentPage();
    }

    /**
     * Stops the display manager
     */
    public void stop() {

        currentPage.onExit();

        running = false;
        ui.close();

        if (mainFrame != null) {
            mainFrame.dispose();
        }
    }

    /**
     * Checks if the display manager is running
     * 
     * @return true if its running
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Gets the ui type
     * 
     * @return the ui type
     */
    public UI getUI() {
        return ui;
    }

    private MenuOption getGlobalOption(String input) {

        return switch (input) {
            case "b" -> MenuOption.BACK;
            case "m" -> MenuOption.MAIN;
            case "x" -> MenuOption.EXIT;
            default -> null;
        };
    }
}