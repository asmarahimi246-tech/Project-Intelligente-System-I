package app.games.common.move;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * The input for a player
 */
public class PlayerInput {
    private final BlockingQueue<Move> moves =
            new LinkedBlockingQueue<>();
    private final BlockingQueue<String> names =
            new LinkedBlockingQueue<>();

    /**
     * Submits a move
     * 
     * Called by CLI or GUI
     * 
     * @param move the move to submit
     */
    public void submitMove(Move move) {
        moves.offer(move);
    }

    /**
     * Submits a name
     * 
     * @param name the name to submit
     */
    public void submitName(String name) {names.offer(name); }

    /**
     * Waits for a move
     * 
     * Called by the game loop
     * 
     * @return the move
     */
    public Move awaitMove() {
        try {
            return moves.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Game interrupted", e);
        }
    }

    /**
     * Waits for a name
     * 
     * @return the name
     */
    public String awaitName() {
        try {
            return names.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Game interrupted", e);
        }
    }
}