package app.games.tictactoe;

import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import app.games.tictactoe.model.TicTacToeMove;
import app.uiPages.context.Page;
import app.util.Config;
import app.util.ScannerSingleton;
import app.util.cliInputFields.CLIIntegerField;
import app.App;
import app.games.framework.components.Board;
import app.games.framework.game.Game;
import app.games.framework.game.GamePage;
import app.games.framework.game.GameState;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;

/**
 * <pre>
 * &gt; displays the game to the user
 * &gt; prints to the terminal for now
 *
 * EX:
 * &gt; printBoard() --&gt; gets the board state from the game and prints it
 * </pre>
 */
public class TicTacToePage extends Page implements GamePage {
    private TicTacToeGame game;
    private final JButton[][] buttons = new JButton[3][3];
    private final BlockingQueue<TicTacToeMove> moves =
            new ArrayBlockingQueue<>(1);

    private boolean acceptingMoves = false;

    /**
     * TODO:
     */
    private void printInvalidMove() {
        if (Config.SWING_SUPPORTED) {
            JOptionPane.showMessageDialog(App.getApplicationFrame(), "That square is occupied. Choose an empty square."
            );
        } else {
            System.out.println("That square is occupied. Choose an empty square.");
        }
    }

    @Override
    public void createSwingUi() {
        removeAll();
        setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            JButton button = new JButton();
            button.setBackground(Color.DARK_GRAY);
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 120));

            final int row = i / 3;
            final int col = i % 3;

            buttons[row][col] = button;

            button.addActionListener(event -> {
                if (!acceptingMoves) {
                    return;
                }

                Board board = game.model.getBoard();

                if (!board.getByPos(new Vector2(row, col)).isEmpty()) {
                    printInvalidMove();
                    return;
                }

                acceptingMoves = false;
                refreshBoard();

                TicTacToeMove move = new TicTacToeMove(new Vector2(row, col));
                moves.offer(move);
            });

            add(button);
        }

        refreshBoard();
    }

    /**
     * refresh board
     */
    private void refreshBoard() {
        Board board = game.model.getBoard();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Player owner = board.getByPos(new Vector2(row, col)).getOwner();

                if (owner == null) {
                    buttons[row][col].setText("");
                } else {
                    buttons[row][col].setText(game.getSymbol(owner));
                }

                buttons[row][col].setEnabled(acceptingMoves);
            }
        }
    }

    /**
     * show result
     * 
     * @param message the message to show
     */
    public void showResult(String message) {
        if (!Config.SWING_SUPPORTED) {
            System.out.println(message);
            Board board = game.model.getBoard();
            printBoard(board);
            return;
        }

        SwingUtilities.invokeLater(() -> {
            acceptingMoves = false;
            refreshBoard();
            JOptionPane.showMessageDialog(App.getApplicationFrame(), message);
        });
    }

    @Override
    public void createCLI() {
        System.out.println();
        System.out.println("=== Tic Tac Toe ===");
        System.out.println("the board looks like this");
        Board board = game.model.getBoard();
        printBoard(board);

        String name = game.model.getCurrentPlayer().getName();
        System.out.println("its your turn " + name);
    }

    /**
     * Prints the board
     * 
     * @param board the board to print
     */
    private void printBoard(Board board) {
        String toPrint = "";

        // loop trough all tiles
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                // get the owner of a tile
                Player owner = board.getByPos(new Vector2(row, col)).getOwner();

                // add spacer
                if (col != 0) {
                    toPrint += "|";
                }

                // check if its null
                if (owner == null) {
                    // get id
                    int id = (row)*3 + col + 1;
                    toPrint += "" + id;
                } else {
                    // Place first char of name if or x
                    toPrint += game.getSymbol(owner);
                }
            }
            toPrint += "\n";
        }
        System.out.println(toPrint);
    }

    /**
     * Sets the game
     * @param game the game
     */
    public void setGame(Game game) {
        this.game = (TicTacToeGame) game;
    }

    /**
     * Requests a move
     * 
     * @return the move
     */
    public TicTacToeMove requestMove() {

        if (!Config.SWING_SUPPORTED) {
            return cliInput();
        } 

        SwingUtilities.invokeLater(() -> {
            acceptingMoves = true;
            refreshBoard();
        });

        try {
            return moves.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            game.state = GameState.forfeited(game.model.getCurrentPlayer());

            // questionable
            throw new IllegalStateException("Waiting for a move was interrupted", e);
        }
    }

    /**
     * Gets input from the cli
     * 
     * @return a move
     */
    private TicTacToeMove cliInput() {

        // get input
        System.out.println("give number (1-9)");
        Scanner scanner = ScannerSingleton.getInstance();
        CLIIntegerField xfield = new CLIIntegerField.Builder(scanner, "Something went wrong.")
            .max(9)
            .min(1)
            .defaultInput(2)
            .build();
        int number = xfield.getInput();

        int index = number - 1;
        int row = index / 3;
        int col = index % 3;


        return new TicTacToeMove(new Vector2(row, col));
    }

    @Override
    public void close() {
        super.close();
    }
}
