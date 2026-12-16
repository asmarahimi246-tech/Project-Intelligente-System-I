package app.games.common.move;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class PlayerInput {
    private final BlockingQueue<Move> moves =
            new LinkedBlockingQueue<>();
    private final BlockingQueue<String> names =
            new LinkedBlockingQueue<>();

    // Called by CLI or GUI
    public void submitMove(Move move) {
        moves.offer(move);
    }

    public void submitName(String name) {names.offer(name); }

    // Called by the game loop
    public Move awaitMove() {
        try {
            return moves.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Game interrupted", e);
        }
    }

    public String awaitName() {
        try {
            return names.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Game interrupted", e);
        }
    }
}