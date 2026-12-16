package app;

import app.ui.commands.MenuOption;

import javax.swing.*;
import java.util.function.Consumer;

public class GlobalMenu {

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

    public static void createCLI() {
        System.out.println("[b] Back");
        System.out.println("[m] Return to Main Menu");
        System.out.println("[x] Exit");
    }
}