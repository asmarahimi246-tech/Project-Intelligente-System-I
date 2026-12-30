package app.ui.types;

import java.util.Scanner;

/**
 * CLI
 */
public class CLI implements UI {
    private final Scanner scanner = new Scanner(System.in);

    @Override 
    public String getInput() {
        return scanner.nextLine();
    }

    @Override
    public void close() {
        scanner.close();
    }
}