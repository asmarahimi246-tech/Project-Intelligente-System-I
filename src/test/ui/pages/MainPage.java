package test.ui.pages;


import test.ui.OptionMenu;
import test.ui.UI;
import test.ui.commands.MenuOption;

import javax.swing.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class MainPage extends Page {
    public MainPage(UI ui) {
        super(ui);
    }

    @Override
    public void createGUI(
            JPanel panel,
            Consumer<MenuOption> dispatch) {

        JButton startBtn = new JButton("Start");
        JButton settingsBtn = new JButton("Settings");

        ArrayList<JButton> buttons = new ArrayList<>();
        buttons.add(startBtn);
        buttons.add(settingsBtn);

        OptionMenu menu = new OptionMenu(buttons, "app.Main Menu");

        startBtn.addActionListener(e ->
                dispatch.accept(MenuOption.START)
        );

        settingsBtn.addActionListener(e ->
                dispatch.accept(MenuOption.SETTINGS)
        );
    }

    @Override
    public void createCLI() {

        System.out.println("\n== app.Main Menu ==\n");
        System.out.println("[p] Play a game");
        System.out.println("[x] Exit app");

        System.out.print("\nEnter choice: ");
    }

    @Override
    public MenuOption getCLIMenuOption() {

        setChoice(ui.getInput());

        return switch (choice) {
            case "p" -> MenuOption.START;
            case "x" -> MenuOption.EXIT;
            default -> MenuOption.INVALID;
        };
    }
}

//    private Component comp;
//    private Command cmd;
//
//    public MainPage(UI app.ui) {
//        super(app.ui);
//    }
//
//    @Override
//    public void createGUI(@NotNull JPanel panel) {
//        // TODO: make swing main menu
//        this.comp = panel;
//
//        JTextField field = new JTextField();
//        field.setEditable(false);
//
//        JButton playBtn = new JButton("Play");
//
//        playBtn.addActionListener(new ActionListener() {
//
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                JButton btn = (JButton) e.getSource();
//
//                setChoice(btn.getText());
//            }
//        });
//
//        panel.add(playBtn);
//        panel.add(field);
//
//        panel.setVisible(true);
//    }
//
//    @Override
//    public void createCLI() {
//        System.out.println("\n== app.Main Menu ==\n");
//        System.out.println("[p] Play a game");
//        System.out.println("[x] Exit app");
//        System.out.print("\nEnter menu option: ");
//    }
//
//
//    @Override
//    public MenuOption getMenuOption() {
//        setChoice(app.ui.getInput());
//
//        return switch (choice) {
//            case "p" -> MenuOption.PLAY;
//            case "x" -> MenuOption.EXIT;
//            default -> MenuOption.INVALID;
//        };
//    }