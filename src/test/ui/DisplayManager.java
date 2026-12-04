
package test.ui;


import test.ui.commands.*;
import test.ui.pages.MainPage;
import test.ui.pages.Page;

import javax.swing.*;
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
            setupGUI();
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

            MenuOption option = currentPage.getCLIMenuOption();

            dispatch(option);
        }
    }

    private void setupGUI() {

        mainFrame = new MainFrame();
        panel = mainFrame.getMainPanel();


        mainFrame.show();
    }

    private void renderCurrentPage() {

        if (!running) {
            return;
        }

        if (uiType == UiOption.GUI) {

            // All Swing modifications must happen on EDT.
            if (!SwingUtilities.isEventDispatchThread()) {
                SwingUtilities.invokeLater(this::renderCurrentPage);
                return;
            }

            panel.removeAll();

            currentPage.createGUI(panel, this::dispatch);

            panel.revalidate();
            panel.repaint();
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

    public UiOption getUIType() {
        return uiType;
    }

}

//private final Map<MenuOption, Command> globalCommands =
//        new EnumMap<>(MenuOption.class);
//
//private final UI app.ui;
//private final UiOption uiType;
//
//private JPanel panel;
//
//private Page currentPage;
//private final LinkedList<Page> pageHistory = new LinkedList<>();
//
//// Keep this atomic only if another thread reads/resets it.
//private final AtomicBoolean changed = new AtomicBoolean(true);
//
//private boolean running = true;
//
//
//public DisplayManager(UiOption uiType) {
//    this.uiType = uiType;
//
//    switch (uiType) {
//        case CLI -> this.app.ui = new CLI();
//        case GUI -> {
//            this.app.ui = new GUI();
//            setupGUI();
//        }
//        default -> {
//            stop();
//            throw new IllegalArgumentException("Invalid UI type");
//        }
//    }
//
//    this.currentPage = new MainPage(app.ui);
//    pageHistory.addLast(currentPage);
//
//    registerGlobalCmds();
//}
//
//private void registerGlobalCmds() {
//
////        globalCommands.put(
////                MenuOption.BACK,
////                new BackCmd(this)
////        );
//
//    globalCommands.put(
//            MenuOption.MAIN,
//            new ToMainMenuCmd(this)
//    );
//
////        globalCommands.put(
////                MenuOption.EXIT,
////                new ExitCmd(this)
////        );
////
////        globalCommands.put(
////                MenuOption.PLAY,
////                new StartCmd(this)
////        );
////
//    globalCommands.put(
//            MenuOption.INVALID,
//            new InvalidOptionCmd(this)
//    );
//}
//
///**
// * app.Main UI execution loop.
// */
//public void run() {
//    displayCurrentPage();
//    handleMenuChoice();
//}
//
//public void displayCurrentPage() {
//    switch (uiType) {
//        case CLI -> currentPage.createCLI();
//        case GUI -> currentPage.createGUI(panel);
//    }
//}
//
//public void setupGUI() {
//    MainFrame mainFrame = new MainFrame();
//    panel = mainFrame.getMainPanel();
//    mainFrame.show();
//}
//
//public void handleMenuChoice() {
//
//    MenuOption option = currentPage.getMenuOption();
//
//    // check global commands first
//    Command command = globalCommands.get(option);
//
//    if (command != null) {
//        command.execute();
//        return;
//    }
//
//    // then let the current menu handle it
//    currentPage.executeCommand(option);
//}
//
///**
// * Navigate to a new menu.
// */
//public void setCurrentPage(Page page) {
//    currentPage = page;
//    pageHistory.addLast(page);
//    changed.set(true);
//}
//
///**
// * Return to the previous menu.
// */
//public void goBack() {
//    pageHistory.removeLast();
//    currentPage = pageHistory.getLast();
//    changed.set(true);
//}
//
//public void refresh() {
//    currentPage = pageHistory.getLast();
//    changed.set(true);
//}
//
///**
// * Return to the main menu and reset navigation history.
// */
//public void returnToMainMenu() {
//    Page mainPage = new MainPage(app.ui);
//
//    pageHistory.clear();
//    pageHistory.addLast(mainPage);
//
//    currentPage = mainPage;
//
//    changed.set(true);
//}
//
///**
// * Stop the UI loop.
// */
//public void stop() {
//    running = false;
//    app.ui.close();
//}
//
//public boolean hasChanged() {
//    return changed.getAndSet(false);
//}
//
//public boolean isRunning() {
//    return running;
//}
//
//public UI getUI() { return app.ui; }