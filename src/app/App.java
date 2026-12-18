package app;

import javax.swing.SwingUtilities;

import app.ui.DisplayManager;
import app.ui.UiOption;

/**
 * The application
 */
public class App {
    private UiOption uiType = Config.UI_TYPE;
    private DisplayManager display;

    /**
     * Runs the app
     */
    public void run() {
        switch (uiType) {
            case CLI -> {
                display = new DisplayManager(uiType);
                display.run();
            }
            case GUI -> {
                SwingUtilities.invokeLater(() -> {
                    display = new DisplayManager(uiType);
                    display.run();
                });
            }
        }
    }

//    private void setUiType() {
//        JOptionPane
//    }
}