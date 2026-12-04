package test.ui.pages;

import test.ui.UI;
import test.ui.commands.Command;
import test.ui.commands.MenuOption;

import javax.swing.*;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public abstract class Page {
    protected final UI ui;
    protected String choice;

    private final Map<MenuOption, Command> commands =
            new EnumMap<>(MenuOption.class);

    public Page(UI ui) {
        this.ui = ui;
    }

    // GUI implementation
    public abstract void createGUI(
            JPanel panel,
            Consumer<MenuOption> dispatch
    );

    // CLI implementation
    public abstract void createCLI();

    public abstract MenuOption getCLIMenuOption();

    protected void setChoice(String choice) {
        this.choice = choice;
    }

    protected void addCommand(
            MenuOption option,
            Command command) {

        commands.put(option, command);
    }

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