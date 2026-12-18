package app;

import app.ui.commands.MenuOption;

import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * GlobalMenu
 */
public class GlobalMenu {

    /**
     * Creates a GUI
     * 
     * @param dispatch a way to dispatch actions
     * @return the Jpannel
     */
    public static JPanel createGUI(Consumer<MenuOption> dispatch) {

        JButton backBtn = new JButton("Back");
        JButton mainBtn = new JButton("Main Menu");


        backBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BACK));

        mainBtn.addActionListener(e ->
                dispatch.accept(MenuOption.MAIN));


        JPanel panel = new JPanel();

        panel.add(backBtn);
        panel.add(mainBtn);

        return panel;
    }

    /**
     * Creates a CLI
     */
    public static void createCLI() {
        System.out.println("[b] Back");
        System.out.println("[m] Return to Main Menu");
        System.out.println("[x] Exit");
    }
}