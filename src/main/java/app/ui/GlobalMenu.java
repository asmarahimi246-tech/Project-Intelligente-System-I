package app.ui;

import app.ui.commands.MenuOption;

import javax.swing.*;
import javax.swing.Box.Filler;
import java.awt.*;
import java.util.function.Consumer;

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

        JPanel navPanel = new JPanel(new GridBagLayout());

        JButton homeBtn = new JButton(
                new ImageIcon("resources/icons/home.png")
        );

        JButton backBtn = new JButton(
                new ImageIcon("resources/icons/return.png")
        );

        homeBtn.setMinimumSize(new Dimension(50, 50));
        homeBtn.setPreferredSize(new Dimension(75, 75));

        backBtn.setMinimumSize(new Dimension(50, 50));
        backBtn.setPreferredSize(new Dimension(75, 75));

        backBtn.addActionListener(e ->
                dispatch.accept(MenuOption.BACK));

        homeBtn.addActionListener(e ->
                dispatch.accept(MenuOption.MAIN));

        createLayout(navPanel, homeBtn, backBtn);

        return navPanel;
    }

    private static void createLayout(
            JPanel navPanel,
            JButton homeBtn,
            JButton backBtn) {

        Dimension mainMin = new Dimension(175, 0);
        Dimension mainMax = new Dimension(175, 32767);

        Filler left = new Filler(mainMin, mainMin, mainMax);
        Filler right = new Filler(mainMin, mainMin, mainMax);

        Dimension verticalMin = new Dimension(0, 25);
        Dimension horizontalMin = new Dimension(50, 0);

        Filler vertical = new Filler(
                verticalMin,
                verticalMin,
                new Dimension(32767, 25)
        );

        Filler horizontal = new Filler(
                horizontalMin,
                horizontalMin,
                new Dimension(50, 32767)
        );

        GridBagConstraints gbc = new GridBagConstraints();

        // HOME BUTTON
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.1;

        navPanel.add(homeBtn, gbc);

        // BACK BUTTON
        gbc = new GridBagConstraints();

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.1;

        navPanel.add(backBtn, gbc);

        // VERTICAL FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;

        navPanel.add(vertical, gbc);

        // HORIZONTAL FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        navPanel.add(horizontal, gbc);

        // LEFT FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.66;

        navPanel.add(left, gbc);

        // RIGHT FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 4;
        gbc.gridy = 0;
        gbc.weightx = 0.66;

        navPanel.add(right, gbc);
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