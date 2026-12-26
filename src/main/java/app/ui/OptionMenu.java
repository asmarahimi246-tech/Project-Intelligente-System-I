package app.ui;

import app.Config;

import app.Config;

import javax.swing.*;
import javax.swing.Box.Filler;
import java.awt.*;

/**
 * OptionMenu
 * 
 * Has buttons with options that you can select
 */
public class OptionMenu  {

    private final JButton[] options;
    private final String title;

    private JPanel panel;

    private Filler topFiller;
    private Filler bottomFiller;
    private Filler mainPanelFillerL;
    private Filler mainPanelFillerR;

    /**
     * Makes an option menu
     * 
     * @param options the options to choose from
     * @param title the title of the menu
     */
    public OptionMenu(JButton[] options, String title) {
        this.options = options;
        this.title = title;

        initialize();
    }

    /**
     * Initializes the options
     */
    private void initialize() {

        panel = new JPanel(new GridBagLayout());

        createFillers();
        createBtnPanel();
        createLayout();
    }

    private void createFillers() {
        Dimension min = new Dimension(175, 0);
        Dimension max = new Dimension(175, 32767);

        mainPanelFillerL = new Filler(min, min, max);
        mainPanelFillerR = new Filler(min, min, max);

        min = new Dimension(0, 125);
        max = new Dimension(32767, 125);

        topFiller = new Filler(min, min, max);
        bottomFiller = new Filler(min, min, max);
    }

    private void createBtnPanel() {
        JPanel buttonPanel = new JPanel();

        buttonPanel.setMinimumSize(new Dimension(250, 225));
        buttonPanel.setPreferredSize(new Dimension(250, 225));

        int rows = options.length + 1;

        buttonPanel.setLayout(
                new GridLayout(rows, 0, 0, 25)
        );

        for (JButton button : options) {

            button.setFont(Config.SMALL_FONT);
            button.setMinimumSize(new Dimension(200, 50));
            button.setPreferredSize(new Dimension(200, 75));

            buttonPanel.add(button);
        }

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.1;
        gbc.weighty = 0.1;

        panel.add(buttonPanel, gbc);
    }

    private void createLayout() {

        GridBagConstraints gbc = new GridBagConstraints();

        // TITLE
        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(Config.MEDIUM_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.1;
        gbc.weighty = 0.1;

        panel.add(titleLabel, gbc);

        // TOP FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.weightx = 0.1;
        gbc.weighty = 0.1;

        panel.add(topFiller, gbc);

        // BOTTOM FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.VERTICAL;
        gbc.weightx = 0.1;
        gbc.weighty = 0.2;

        panel.add(bottomFiller, gbc);

        // LEFT FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.66;

        panel.add(mainPanelFillerL, gbc);

        // RIGHT FILLER
        gbc = new GridBagConstraints();

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.66;

        panel.add(mainPanelFillerR, gbc);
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