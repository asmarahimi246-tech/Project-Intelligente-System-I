package app.ui;

import app.Config;

import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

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

    /**
     * Initializes the options
     */
    private void initialize() {

        int rows = options.length + 1;

        panel = new JPanel(new GridLayout(rows, 1, 0, 20));

        // add title
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(Config.MEDIUM_FONT);

        panel.add(titleLabel);

        addOptions();
    }

    /**
     * Adds options to the menu
     */
    private void addOptions() {
        // add buttons
        for (JButton option : options) {
            panel.add(option);
        }
    }

    /**
     * Gets the panel of the menu
     * 
     * @return the panel
     */
    public JPanel getPanel() {
        return panel;
    }
}