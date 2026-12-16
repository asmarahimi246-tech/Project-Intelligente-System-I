package app.ui;

import app.Config;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * OptionMenu
 * 
 * Has buttons with options that you can select
 */
public class OptionMenu  {
    private final JButton[] options;
    private final String title;
    private JPanel panel;

    /**
     * Makes an option menu
     * 
     * @param options the options to choose from
     * @param title the title of the menu
     */
    public OptionMenu(JButton[] options,
                      String title) {
        this.options = options;
        this.title = title;
        initialize();
    }

    private void initialize() {

        int rows = options.length + 1;

        panel = new JPanel(new GridLayout(rows, 1, 0, 20));

        // add title
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(Config.MEDIUM_FONT);

        panel.add(titleLabel);

        addOptions();
    }

    private void addOptions() {
        // add buttons
        for (JButton option : options) {
            panel.add(option);
        }
    }

    public JPanel getPanel() {
        return panel;
    }
}