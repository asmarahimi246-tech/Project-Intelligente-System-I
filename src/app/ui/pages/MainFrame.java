package app.ui.pages;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.FlatCarbonIJTheme;
import com.formdev.flatlaf.intellijthemes.FlatCobalt2IJTheme;

import app.util.ResourceLoader;

import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * The main frame of the application
 */
public class MainFrame {
    private JFrame frame;
    private JPanel mainPanel = new JPanel();
    private JPanel contentPanel;

    /**
     * Initializes the frame
     */
    public MainFrame() {
        initialize();
    }

    /**
     * Shows the frame
     */
    public void show() {
        frame.setVisible(true);
    }

    /**
     * Disposes the frame
     */
    public void dispose() {
        frame.dispose();
    }

    /**
     * Initializes the frame
     */
    private void initialize() {
        frame = new JFrame("Game App");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(800, 800);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        frame.add(mainPanel);


        JMenuBar menuBar = new JMenuBar();

        JMenuItem settingsIcon = new JMenuItem(new ImageIcon(ResourceLoader.loadResource("icons/settings.png")));
        settingsIcon.setMaximumSize(new Dimension(32,32));
        settingsIcon.setIconTextGap(0);

        JMenu themeMenu = new JMenu("Themes");
        themeMenu.setIcon(new ImageIcon(ResourceLoader.loadResource("icons/color.png")));
        JMenuItem flLight = new JMenuItem("FlatLaf Light");
        JMenuItem flDark = new JMenuItem("FlatLaf Dark");
        JMenuItem carbon = new JMenuItem("Carbon");
        JMenuItem cobalt = new JMenuItem("Cobalt");

        themeMenu.add(flLight);
        themeMenu.add(flDark);
        themeMenu.add(carbon);
        themeMenu.add(cobalt);

        menuBar.add(themeMenu);
        menuBar.add(settingsIcon);

        frame.setJMenuBar(menuBar);

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            SwingUtilities.updateComponentTreeUI(frame);
        } catch (UnsupportedLookAndFeelException ex) {
            throw new RuntimeException(ex);
        }

        flLight.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(new FlatLightLaf());
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
            });
        });

        flDark.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(new FlatDarkLaf());
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
            });
        });

        carbon.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(new FlatCarbonIJTheme());
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
            });
        });

        cobalt.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(new FlatCobalt2IJTheme());
                    SwingUtilities.updateComponentTreeUI(frame);
                } catch (UnsupportedLookAndFeelException ex) {
                    throw new RuntimeException(ex);
                }
            });
        });
    }

    /**
     * Sets the content pane of a the frame
     * 
     * @param newPanel
     */
    public void setContentPanel(JPanel newPanel) {
        mainPanel = newPanel;

        frame.setContentPane(mainPanel);

        frame.revalidate();
        frame.repaint();
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JFrame getFrame() {
        return frame;
    }
}