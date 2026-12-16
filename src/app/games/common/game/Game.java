package app.games.common.game;

import app.games.common.player.Player;

import java.util.List;
import java.util.Random;

/**
 * A runnable game
 */
public class Game implements Runnable {
    private final GameController controller;
    private final GameView view;
    private final GameModel model;
    private final List<Player> players;
    private Player currentPlayer;
    private char[] board;
    private Player winner;

    /**
     * Makes a game
     * 
     * @param controller the controller for the game
     * @param players the players playing the game
     */
    public Game(GameController controller,
                List<Player> players) {
        this.controller = controller;
        this.players = players;
        this.model = controller.model;
        this.view = controller.view;
        this.board = model.getBoard().board();
    }

    @Override
    public void run() {
        play();
    }

    /**
     * Plays a game
     */
    private void play() {
        setPlayerNames();
        char currentSymbol;
        int counter = 0;

        view.displayBoard(board);
        currentPlayer = players.get(new Random().nextInt(players.size()));


        while (true) {
            for (Player player : players) {

                if (model.isGameOver()) {
                    model.setResult(GameResult.WIN);
                    winner = currentPlayer;
                    view.displayGameResult(model.getResult(), winner);
                    return;
                }

                if (player != currentPlayer) {
                    currentPlayer = player;
                }
                controller.turn(currentPlayer, counter);
                counter++;
            }
        }
    }

    /**
     * Sets the name of the players
     */
    private void setPlayerNames() {
        int playerNr = 1;
        view.displayMessage("\nNames are not case sensitive and must be unique\n");
        for (Player player : players) {

            if (player.getName() == null) {

                view.displayPrompt("Player " + playerNr + ", Please enter your name: ");
                player.setName();

                if (playerNr == 2) {
                    view.displayMessage("");
                }

                playerNr++;
            }
        }
    }

    /**
     * Gets the name of the game
     * 
     * @return the name
     */
    public String getGameName() {
        String toReturn = controller.toString();
        toReturn = toReturn.substring(0,toReturn.length()-10);
        return toReturn;
    }

    /**
     * Gets the view of the game 
     * 
     * @return the view
     */
    public GameView getView() {
        return view;
    }
}
//
//private final GameController controller;
//private final List<Player> players;
//private Player p1;
//private Player p2;
//private boolean running;
//
//public Game(GameController controller,
//            List<Player> players) {
//    this.controller = controller;
//    this.players = players;
//    setPlayers();
//    this.p1 = getPlayer1();
//    this.p2 = getPlayer2();
//}
//
//public Player getPlayer1() {
//    return p1;
//}
//
//public Player getPlayer2() {
//    return p2;
//}
//
//public GameController getController() {
//    return controller;
//}
//
//private void setPlayers() {
//    p1 = players.getFirst();
//    p2 = players.getLast();
//}
//
//public boolean isRunning() {
//    return running;
//}
//
//private void endGame() {
//    running = false;
//}
//
//public void playGame() {
//    while (running) {
//        controller.play();
//    }
//    endGame();
//}