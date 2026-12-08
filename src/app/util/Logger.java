package app.util;

import java.awt.HeadlessException;
import java.io.PrintWriter;
import java.io.StringWriter;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import app.App;

/**
 * very simple
 * Logger
 */
public class Logger {

    /**
     * logs the message when DEBUG is set to true in the config
     * 
     * @param message the message
     */
    public static void logDebug(String message) {
        if (Config.DEBUG) {
            System.out.println(message);
        }
    }

    /**
     * logs the error
     * 
     * with the error
     * 
     * @param message the message
     * @param error the error
     */
    public static void logErr(String message, Throwable error) {
        StringWriter writer = new StringWriter();
        error.printStackTrace(new PrintWriter(writer));

        logErr(message + System.lineSeparator() + writer);
    }

    /**
     * logs the error
     * 
     * @param message the message
     */
    public static void logErr(String message) {
        System.err.println(message);
        try {
            if (Config.SWING_SUPPORTED) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(App.getApplicationFrame(), message,"Error",JOptionPane.ERROR_MESSAGE);
                });
            }
        } catch (HeadlessException e) {
            System.err.println("swing crashed");
            Config.SWING_SUPPORTED = false;
        }

    }
}
