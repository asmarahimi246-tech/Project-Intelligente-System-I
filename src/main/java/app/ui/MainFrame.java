package app.ui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.*;

public class MainFrame {

    private JFrame frame;

    private JPanel contentContainer =
            new JPanel(new GridBagLayout());

    private JPanel navPanel;

    public MainFrame() {
        initialize();
    }

    public void show() {
        frame.setVisible(true);
    }

    public void dispose() {
        frame.dispose();
    }

    private void initialize() {

        frame = new JFrame("Game App");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridBagLayout());

        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int size = Math.max(frame.getWidth(), frame.getHeight());
                frame.setSize(size, size);
            }
        });

        createMenuBar();

        // MAIN PANEL POSITION
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1;
        gbc.weighty = 0.1;
        gbc.fill = GridBagConstraints.BOTH;

        frame.add(contentContainer, gbc);

        // NAV PANEL POSITION
        gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // set default theme
        setTheme(new FlatCarbonIJTheme());
    }

    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu settings = new JMenu("Settings");
        settings.setIcon(new ImageIcon("resources/icons/settings.png"));

        JMenu themes = new JMenu("Themes");
        themes.setIcon(new ImageIcon("resources/icons/color.png"));

        JMenuItem flLight = new JMenuItem("FlatLaf Light");
        JMenuItem flDark = new JMenuItem("FlatLaf Dark");
        JMenuItem carbon = new JMenuItem("Carbon");
        JMenuItem cobalt = new JMenuItem("Cobalt");

        themes.add(flLight);
        themes.add(flDark);
        themes.add(carbon);
        themes.add(cobalt);

        menuBar.add(themes);
        menuBar.add(settings);

        frame.setJMenuBar(menuBar);

        // ActionListeners for theme change
        flLight.addActionListener(e ->
                setTheme(new FlatLightLaf()));

        flDark.addActionListener(e ->
                setTheme(new FlatDarkLaf()));

        carbon.addActionListener(e ->
                setTheme(new FlatCarbonIJTheme()));

        cobalt.addActionListener(e ->
                setTheme(new FlatCobalt2IJTheme()));
    }

    private void setTheme(LookAndFeel theme) {

        try {
            UIManager.setLookAndFeel(theme);
            SwingUtilities.updateComponentTreeUI(frame);
        } catch (UnsupportedLookAndFeelException ex) {
            throw new RuntimeException(ex);
        }
    }

    public void setContentPanel(
            JPanel newContent,
            JPanel newNavPanel) {

        contentContainer.removeAll();

        // CONTENT PANEL
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.1;
        gbc.weighty = 0.1;
        gbc.fill = GridBagConstraints.BOTH;

        contentContainer.add(newContent, gbc);

        // REMOVE OLD NAV PANEL
        if (navPanel != null) {
            frame.remove(navPanel);
        }

        navPanel = newNavPanel;

        // NAV PANEL POSITION
        if (navPanel != null) {

            gbc = new GridBagConstraints();

            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.fill = GridBagConstraints.HORIZONTAL;

            frame.add(navPanel, gbc);
        }

        frame.revalidate();
        frame.repaint();
    }

    public JPanel getMainPanel() {
        return contentContainer;
    }
}