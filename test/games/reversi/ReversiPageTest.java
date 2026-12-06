package games.reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.games.reversi.players.LocalPlayer;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;
import app.games.reversi.ReversiGame;
import app.games.reversi.ReversiPage;

import java.util.ArrayList;
import java.awt.Color;

import javax.swing.JButton;

public class ReversiPageTest {
    private ReversiGame game;
    private ReversiPage page;
    private LocalPlayer playerBlack;
    private LocalPlayer playerWhite;

    /**
     * Make a new game and page before each test
     */
    @BeforeEach
    void makeGameAndPage() {
        playerBlack = new LocalPlayer(null);
        playerWhite = new LocalPlayer(null);

        ArrayList<Player> players = new ArrayList<>();
        players.add(playerBlack);   // First player is black
        players.add(playerWhite);   // Second is white

        page = new ReversiPage();
        game = new ReversiGame(page, players, 100);
        page.setGame(game);
    }

    /**
     * Board should have 8 * 8 = 64 buttons
     */
    @Test
    void boardHas64Buttons() {
        page.createSwingUi();

        assertEquals(64, page.getComponentCount());
    }

    /**
     * All buttons should start empty
     */
    @Test
    void buttonsStartEmpty() {
        page.createSwingUi();

        for (int i = 0; i < 64; i++) {
            JButton button = (JButton) page.getComponent(i);
            assertEquals("", button.getText());
        }
    }

    /**
     * Owned squares should show a dot
     */
    @Test
    void ownedSquaresShowsDot() {
        game.model.getBoard().getByPos(new Vector2(3, 4)).setOwner(playerBlack);

        page.createSwingUi();

        JButton button = (JButton) page.getComponent(28); // 3 * 8 + 4
        assertEquals("\u25CF", button.getText());   //  The dot ● character
    }

    /**
     *  First player's pieces should be black, second player's white
     */
    @Test
    void piecesHaveTheRightColor() {
        game.model.getBoard().getByPos(new Vector2(3, 4)).setOwner(playerBlack);
        game.model.getBoard().getByPos(new Vector2(3, 3)).setOwner(playerWhite);

        page.createSwingUi();

        JButton blackButton = (JButton) page.getComponent(28);
        JButton whiteButton = (JButton) page.getComponent(27);
        assertEquals(Color.BLACK, blackButton.getForeground());
        assertEquals(Color.WHITE, whiteButton.getForeground());
    }
}


