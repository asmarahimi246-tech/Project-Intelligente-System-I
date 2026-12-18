package app.ui;

import app.GlobalMenu;
import app.ui.commands.BackCmd;
import app.ui.commands.Command;
import app.ui.commands.ExitCmd;
import app.ui.commands.InvalidOptionCmd;
import app.ui.commands.MenuOption;
import app.ui.commands.StartCmd;
import app.ui.commands.ToMainMenuCmd;
import app.ui.pages.MainFrame;
import app.ui.pages.MainPage;
import app.ui.pages.Page;

import java.awt.BorderLayout;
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
    private final UiOption uiType;

    private JPanel panel;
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
        this.uiType = uiType;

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

        if (uiType == UiOption.GUI) {
            mainFrame = new MainFrame();
            panel = mainFrame.getMainPanel();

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

        if (uiType == UiOption.CLI) {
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

            currentPage.createCLI();
            if (!currentPage.getClass().equals(MainPage.class)) {
                GlobalMenu.createCLI();
            }

            MenuOption option = currentPage.getCLIMenuOption();

            dispatch(option);
        }
    }

    /**
     * Renders the current page
     */
    private void renderCurrentPage() {

        if (!running) {
            return;
        }

        if (uiType == UiOption.GUI) {

            if (!SwingUtilities.isEventDispatchThread()) {
                SwingUtilities.invokeLater(this::renderCurrentPage);
                return;
            }

            panel = currentPage.createGUI(this::dispatch);
            JPanel mainPanel = new JPanel(new BorderLayout());

            if (!currentPage.getClass().equals(MainPage.class)) {

                JPanel globalMenu = GlobalMenu.createGUI(this::dispatch);
                mainPanel.add(globalMenu, BorderLayout.NORTH);

            }

            mainPanel.add(panel, BorderLayout.CENTER);
            mainFrame.setContentPanel(mainPanel);
        }
    }

    /**
     * Executes a selected menu option
     *
     * @param option the selected option
     */
    public void dispatch(MenuOption option) {

        if (uiType == UiOption.GUI &&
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

        if (uiType == UiOption.GUI) {
            renderCurrentPage();
        }
    }

    /**
     * Sets the current page
     * 
     * @param page the page to set
     */
    public void setCurrentPage(Page page) {

        pageHistory.addLast(page);
        currentPage = page;

        renderCurrentPage();
    }

    /**
     * Goes back a page
     */
    public void goBack() {

        if (pageHistory.size() <= 1) {
            return;
        }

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
}