package app;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.lang.reflect.InvocationTargetException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import app.uiPages.LoadingPage;
import app.uiPages.MainPage;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.util.Config;
import app.util.Logger;
import app.util.ScannerSingleton;

/**
 * Runs the app and controls its flow from a high level.
 *
 * Examples:
 * Show the main page.
 * Return to the menu or exit.
 *
 * Sources:
 * Swing event dispatch thread info: https://www.youtube.com/watch?v=PDKyjl9I0EA
 *      Use: for making sure we wait until swing finishes
 */
public class App {
    /** 
     * volatile so the application can close when 
     * a different thread gets an error or 
     * just wants to close the application
     * for example the server listener
     */
    private static volatile boolean RUNNING;

    /**
     * True if the app is stuck
     */
    public static volatile boolean STUCK = false;

    /**
     * The application frame of the app
     */
    private static JFrame applicationFrame;


    /**
     * Constructor
     */
    public App () {
        // swing setup
        if (Config.SWING_SUPPORTED) {
            getApplicationFrame();
        } else {
            applicationFrame = null;
        }
    }

    /**
     * Run the application
     */
    public void run() {
        RUNNING = true;

        // get an instance of the page manager
        PageManager manager = PageManager.getInstance();

        try {
            while (RUNNING) {
                Logger.logDebug("[app]");

                Page page;

                // get the page
                page = manager.waitForNewPage();

                // set the page for swing 
                // this works because page extends JPanel
                // shows a white page if empty
                if (Config.SWING_SUPPORTED) {
                    try {
                        // block EDT until content pane is set
                        // wait for the swing ui to be set before doing open
                        SwingUtilities.invokeAndWait(() -> setContentPane(page));
                    } catch (InvocationTargetException e) {
                        // EDT threw an exception
                        Logger.logErr("Something went wrong. Turning off swing. and using cli as fallback.\n ", e);
                        e.printStackTrace();
                        applicationFrame.dispose();
                        Config.SWING_SUPPORTED = false;
                    } catch (InterruptedException e) {
                        // thread interupted
                        Logger.logErr("Something went wrong.", e);
                        e.printStackTrace();
                        close();
                        break;
                    }
                }

                Logger.logDebug("current page: " + page.toString());

                // open the page 
                try {
                    page.open();   
                } catch (Exception e) {
                    Logger.logErr("uncaught error in a page: returning to main page", e);
                    manager.setCurrentPage(new MainPage());
                }
            }
        } catch (InterruptedException e) {
            Logger.logErr("Something went wrong. Manager got interupted.", e);
        }

        if (Config.SWING_SUPPORTED) {
            applicationFrame.dispose();
        }

        Logger.logDebug("application closing");
    }

    /**
     * Close the application
     * 
     * Static so it can be closed everywhere
     */
    public static void close() {
        Logger.logDebug("closing app");

        PageManager manager = PageManager.getInstance();

        // set to clossing page
        // prevents double swing gui and looks nice
        Page page = new LoadingPage("application closing");
        manager.setCurrentPage(page);

        // close the manager
        manager.close();

        
        // close the scanner
        ScannerSingleton.closeInstance();

        // check if all threads closed correctly
        for (Thread t : Thread.getAllStackTraces().keySet()) {

            // ignoring current thread
            if (t != Thread.currentThread() && t.isAlive() && !t.isDaemon()) {

                // ignore main and swing
                String name = t.getName();
                if (name.equals("main")
                    || name.equals("app.Main.main()")
                    || name.startsWith("AWT-")
                    || name.startsWith("DestroyJavaVM")) {
                    continue;
                }

                Logger.logErr(t.getName() + " still open (did you correctly send an interupt?) \n giving " + t.getName() + " a second chance to close");

                // give the thread a second chance
                t.interrupt();
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }

                // app cant close correctly
                if (t.isAlive()) {
                    STUCK = true;
                    Logger.logErr(t.getName() + " didnt close correctly (probably stuck in an error)");
                }
            }
        }

        RUNNING = false;
    }

    /**
     * shows a page
     * 
     * note: expects the ui to already be build
     * 
     * @param page
     */
    private void setContentPane(JPanel page) {
        applicationFrame.setContentPane(page);
        applicationFrame.getContentPane().setBackground(Config.BACKGROUND_COLOR);
        applicationFrame.revalidate();
        applicationFrame.repaint();
        applicationFrame.setVisible(true);
    }

    /**
     * Gets the frame of the application
     * 
     * Usefull for popup messages
     * 
     * @return the application frame
     */
    public static JFrame getApplicationFrame() {
        if (applicationFrame == null) {
            applicationFrame = new JFrame("applicationFrame");
            applicationFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            applicationFrame.setResizable(false);
            applicationFrame.setSize(1000, 1000);
            applicationFrame.setLocationRelativeTo(null);

            // add a listener to close the application on pressing X
            applicationFrame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    close();
                }
            });
        }
        return applicationFrame;
    }
}