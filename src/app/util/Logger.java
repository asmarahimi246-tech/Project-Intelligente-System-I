package app.util;

import java.awt.HeadlessException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import app.App;

/**
 * Simple thread-safe Logger with file output and duplicate error collapsing.
 */
public class Logger {
    private static final Path ERROR_LOG_PATH = Path.of("error.log");
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static String previousErrKey = "";
    private static int amount = 0;
    private static long previousTime = 0;

    /**
     * Logs the message when DEBUG is set to true in the config.
     *
     * @param message the message
     */
    public static void logDebug(String message) {
        if (Config.DEBUG) {
            System.out.println(message);
        }
    }

    /**
     * Logs an error message along with its stack trace.
     *
     * @param message the message
     * @param error   the throwable error
     */
    public static void logErr(String message, Throwable error) {
        if (error == null) {
            logErr(message);
            return;
        }
        StringWriter writer = new StringWriter();
        error.printStackTrace(new PrintWriter(writer));

        logErr(message + System.lineSeparator() + writer);
    }

    /**
     * Logs an error message to stderr appends it to error.log and shows a Swing dialog if supported
     *
     * @param message the message
     */
    public static synchronized void logErr(String message) {
        String errorKey = extractErrorKey(message);

        // checks if its an repeated error
        // prevents error spam
        if (errorKey.equals(previousErrKey) && (System.currentTimeMillis() - previousTime) < 2000) {
            amount++;
            if (amount > 1) {
                removeLastLineFromFile();
                if (amount < 10) {
                    System.err.print("\033[1A\033[2K\r+" + amount + System.lineSeparator());
                } else if (amount == 10) {
                    System.err.print("and a lot more");
                }
            }
            writeToFile("+" + amount);
            previousTime = System.currentTimeMillis();
        } else {
            amount = 0;
            previousErrKey = errorKey;

            String timestampedEntry = "[" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + "] " + message;
            System.err.println(timestampedEntry);
            writeToFile(timestampedEntry);

            if (Config.SWING_SUPPORTED) {
                SwingUtilities.invokeLater(() -> {
                    try {
                        JOptionPane.showMessageDialog(
                            App.getApplicationFrame(),
                            message,
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    } catch (HeadlessException e) {
                        System.err.println("Swing crashed: " + e.getMessage());
                        Config.SWING_SUPPORTED = false;
                    }
                });
            }

            previousTime = System.currentTimeMillis();
        }
    }

    /**
     * Extracts the first two lines (message + exception summary)
     * 
     * @param message the message to extract the error from
     * 
     * @return the (message + exception summary)
     */
    private static String extractErrorKey(String message) {
        String[] lines = message.split("\\R", 3);
        return lines.length >= 2 ? lines[0] + "\n" + lines[1] : lines[0];
    }

    /**
     * Appends an error entry to the log file without throwing or calling logErr
     *
     * @param entry to write to file
     */
    private static void writeToFile(String entry) {
        try {
            Files.writeString(
                ERROR_LOG_PATH,
                entry + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Failed to write to error log file: " + e.getMessage());
        }
    }

    /**
     * Removes the last line from the log file
     */
    private static void removeLastLineFromFile() {
        if (!Files.exists(ERROR_LOG_PATH)) {
            return;
        }

        try (RandomAccessFile file = new RandomAccessFile(ERROR_LOG_PATH.toFile(), "rw")) {
            long length = file.length();
            if (length == 0) {
                return;
            }

            long pos = length - 1;
            while (pos >= 0) {
                file.seek(pos);
                int b = file.read();
                if (b != '\n' && b != '\r') {
                    break;
                }
                pos--;
            }

            while (pos >= 0) {
                file.seek(pos);
                if (file.read() == '\n') {
                    break;
                }
                pos--;
            }

            file.setLength(pos + 1);
        } catch (IOException e) {
            System.err.println("Failed to remove last line from log file: " + e.getMessage());
        }
    }
}
