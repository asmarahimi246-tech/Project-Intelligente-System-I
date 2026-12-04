package test.ui;

import test.Config;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * OptionMenu
 * 
 * Has buttons with options that you can select
 */
public class OptionMenu  {
    private final ArrayList<JButton> options;
    private final String title;
    private JPanel panel;

    /**
     * Makes an option menu
     * 
     * @param options the options to choose from
     * @param title the title of the menu
     */
    public OptionMenu(ArrayList<JButton> options,
                      String title) {
        this.options = options;
        this.title = title;
        initialize();
    }

    private void initialize() {

        int rows = options.size() + 1;

        panel = new JPanel(new GridLayout(rows, 1, 10, 10));

        // set up options panel
        panel.setBackground(Config.BACKGROUND_COLOR);
        panel.setBorder(Config.BORDER);

        // add title
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setForeground(Config.FOREGROUND_COLOR);
        titleLabel.setFont(Config.MEDIUM_FONT);
        panel.add(titleLabel);

        addOptions();
    }

    protected void show() {
        panel.setVisible(true);
    }


    protected void addOptions() {
        // add buttons
        for (JButton option : options) {
            panel.add(option);
        }
    }
}