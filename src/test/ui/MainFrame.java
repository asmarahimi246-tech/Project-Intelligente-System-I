package test.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame {
    private JFrame window;
    private JPanel panel;

    public MainFrame() {
        initialize();
    }

    public void show() {
        window.setVisible(true);
        panel.setVisible(true);
    }

    public void dispose() {
        window.dispose();
    }

    private void initialize() {
        window = new JFrame("Game app.App");

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        window.setSize(800, 800);
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.setLayout(new BorderLayout(10,10));

        panel = new JPanel();

    }

    protected JPanel getMainPanel() {
        return panel;
    }
}