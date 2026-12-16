package app.ui;

import app.GlobalMenu;
import app.ui.commands.*;
import app.ui.pages.MainFrame;
import app.ui.pages.MainPage;
import app.ui.pages.Page;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;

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

    // Application entry point
    public void run() {

        if (uiType == UiOption.CLI) {
            runCLI();
        } else {
            renderCurrentPage();
        }
    }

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

    // Execute a selected menu option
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

    public void setCurrentPage(Page page) {

        pageHistory.addLast(page);
        currentPage = page;

        renderCurrentPage();
    }

    public void goBack() {

        if (pageHistory.size() <= 1) {
            return;
        }

        pageHistory.removeLast();
        currentPage = pageHistory.getLast();

        renderCurrentPage();
    }

    public void refresh() {

        if (!pageHistory.isEmpty()) {
            currentPage = pageHistory.getLast();
            renderCurrentPage();
        }
    }

    public void returnToMainMenu() {

        Page mainPage = new MainPage(ui);

        pageHistory.clear();
        pageHistory.addLast(mainPage);

        currentPage = mainPage;

        renderCurrentPage();
    }

    public void stop() {

        running = false;
        ui.close();

        if (mainFrame != null) {
            mainFrame.dispose();
        }
    }

    public boolean isRunning() {
        return running;
    }

    public UI getUI() {
        return ui;
    }
}