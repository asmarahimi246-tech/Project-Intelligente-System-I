package app.ui.pages;

import app.ui.UI;
import app.ui.commands.Command;
import app.ui.commands.MenuOption;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

import javax.swing.JPanel;

/**
 * A page 
 * 
 * Contains the visuals of the application
 * Inspired by web pages
 */
public abstract class Page {
    protected final UI ui;
    protected String choice;

    private final Map<MenuOption, Command> commands =
            new EnumMap<>(MenuOption.class);

    /**
     * Makes a page
     * @param ui the ui type
     */
    public Page(UI ui) {
        this.ui = ui;
    }

    /**
     * GUI implementation
     * TODO:
     * 
     * @param dispatch ?
     * 
     * @return a jpanel
     */
    public abstract JPanel createGUI(Consumer<MenuOption> dispatch);

    /**
     * CLI implementation
     */
    public abstract void createCLI();

    /**
     * Gets a CLI menu option
     * 
     * @return the cli menu option
     */
    public abstract MenuOption getCLIMenuOption();

    /**
     * Sets the choice
     * 
     * @param choice
     */
    protected void setChoice(String choice) {
        this.choice = choice;
    }

    /**
     * Add a command to the list of cammands
     * 
     * @param option the option to add
     * @param command the command it executes
     */
    protected void addCommand(
            MenuOption option,
            Command command) {

        commands.put(option, command);
    }

    /**
     * Executes a command for the selected option
     * 
     * @param option the selected option
     */
    public void executeCommand(MenuOption option) {

        Command command = commands.get(option);

        if (command == null) {
            System.out.println("No command found for option " + option);
            return;
        }

        command.execute();
    }


}

//protected final UI app.ui;
//protected String choice;
//
//private final Map<MenuOption, Command> commands =
//        new EnumMap<>(MenuOption.class);
//
//public Page(UI app.ui) {
//    this.app.ui = app.ui;
//}
//
//protected void addCommand(
//        MenuOption option,
//        Command command) {
//    commands.put(option, command);
//}
//
//public void executeCommand(MenuOption option) {
//
//    Command command = commands.get(option);
//
//    if (command == null) {
//        System.out.println("No command found for option " + option);
//        return;
//    }
//
//    command.execute();
//}
//
//public abstract void createGUI(JPanel panel);
//public abstract void createCLI();
//
//protected void setChoice(String choice) {
//    this.choice = choice;
//}
//
//public abstract MenuOption getMenuOption();