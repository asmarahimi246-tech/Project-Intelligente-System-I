package test.ui;

import java.util.Scanner;

public class CLI implements UI {
    private final Scanner scanner = new Scanner(System.in);


    public String getInput() {
        return scanner.nextLine();
    }

    @Override
    public void close() {
        scanner.close();
    }
}