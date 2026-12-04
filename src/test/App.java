package test;

import test.ui.DisplayManager;
import test.ui.UiOption;

import javax.swing.*;


public class App {
    private final UiOption uiType = Config.UI_TYPE;
    private DisplayManager display;

    public void run() {
        switch (uiType) {
            case CLI -> {
                display = new DisplayManager(uiType);
                display.run();
            }
            case GUI -> {
                SwingUtilities.invokeLater(() -> {
                    // TODO: add LAF editing in DisplayManager
                    display = new DisplayManager(uiType);
                    display.run();
                });
            }
        }
    }
}