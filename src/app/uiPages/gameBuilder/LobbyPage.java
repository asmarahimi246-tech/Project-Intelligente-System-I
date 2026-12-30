package app.uiPages.gameBuilder;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.WindowConstants;

import app.games.framework.game.Game;
import app.games.framework.game.GameBuilder;
import app.games.framework.game.GameMode;
import app.network.Client;
import app.network.ServerMessage;
import app.uiPages.BasePage;
import app.uiPages.GamePage;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.uiPages.context.widgets.Button;
import app.uiPages.context.widgets.OptionMenu;
import app.util.Config;
import java.awt.FlowLayout;

public class LobbyPage<G extends Game, B extends GameBuilder<G, B>> extends Page {
    private final B builder;
    private final Client client;
    private final CardLayout layout = new CardLayout();
    private final JPanel screens = new JPanel(layout);
    private final JScrollPane playerList = new JScrollPane();
    private final JLabel status = new JLabel(" ", JLabel.CENTER);
    private final Button findMatch = new Button(event -> startMatchmaking(), "Find match");
    private final Button challengePlayer = new Button(event -> openPlayerList(), "Challenge player");
    private final Timer timer = new Timer(250, event -> updateLobby());
    private final ArrayList<Button> playerButtons = new ArrayList<>();

    private JDialog invitationPopup;
    private String displayedInvitation;
    private boolean busy;
    private boolean waitingForMatch;
    private boolean openingGame;
    private volatile boolean closed;

    public LobbyPage(B builder, Client client) {
        this.builder = builder;
        this.client = client;
    }

    @Override
    public String toString() {
        return "Online game";
    }

    @Override
    public void createSwingUi() {
        setLayout(new BorderLayout(0, 10));
        setBackground(Config.BACKGROUND_COLOR);

        ArrayList<Button> options = new ArrayList<>();
        options.add(findMatch);
        options.add(challengePlayer);
        OptionMenu menu = new OptionMenu(options, "Online game");
        menu.setPreferredSize(new Dimension(240, menu.getPreferredSize().height));

        JPanel lobbyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 5));
        lobbyPanel.setBackground(Config.BACKGROUND_COLOR);
        lobbyPanel.add(menu);

        screens.add(lobbyPanel, "lobby");

        playerList.setBorder(null);
        playerList.getViewport().setBackground(Config.BACKGROUND_COLOR);
        screens.add(playerList, "players");

        add(screens, BorderLayout.CENTER);
        status.setForeground(Config.FOREGROUND_COLOR);
        status.setFont(status.getFont().deriveFont(12f));
        add(status, BorderLayout.SOUTH);

        updateButtons();
        timer.start();
    }

    private void startMatchmaking() {
        builder.setMode(GameMode.ONLINE);
        PageManager.getInstance().setCurrentPage(
                new BasePage(new PlayerPage<G, B>(builder)));
    }

    private void openPlayerList() {
        layout.show(screens, "players");
        if (waitingForMatch) {
            status.setText("Your invite is pending");
            return;
        }
        showPlayers(List.of());
        status.setText("Loading online players");

        runRequest(client::getOnlinePlayers, onlinePlayers -> {
            showPlayers(onlinePlayers);
            if (onlinePlayers.isEmpty()) {
                status.setText("No other players online");
            } else {
                status.setText("Click a player to send a challenge");
            }
        });
    }

    private void showPlayers(List<String> onlinePlayers) {
        playerButtons.clear();

        for (String player : onlinePlayers) {
            Button playerButton = new Button(event -> {
                layout.show(screens, "lobby");
                requestMatch(() -> client.challenge(player, builder.getGameName()), "Challenge sent to " + player + ". Waiting for a match.");
                }, player);

            playerButton.setFont(Config.MEDIUM_FONT.deriveFont(16f));
            playerButton.setPreferredSize(new Dimension(240, 32));
            playerButtons.add(playerButton);
        }

        OptionMenu menu = new OptionMenu(playerButtons, "Online players");
        menu.getComponent(0).setFont(Config.MEDIUM_FONT.deriveFont(18f));
        menu.setPreferredSize(new Dimension(240, menu.getPreferredSize().height));

        Button backButton = new Button(event -> {
            layout.show(screens, "lobby");
            status.setText(" ");
        }, "Back");
        backButton.setFont(Config.MEDIUM_FONT.deriveFont(16f));
        backButton.setPreferredSize(new Dimension(240, 32));

        JPanel column = new JPanel(new BorderLayout(0, 8));
        column.setBackground(Config.BACKGROUND_COLOR);
        column.add(menu, BorderLayout.CENTER);
        column.add(backButton, BorderLayout.SOUTH);

        JPanel centered = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        centered.setBackground(Config.BACKGROUND_COLOR);
        centered.add(column);

        playerList.setViewportView(centered);
    }

    private void showInvitation(ServerMessage invitation) {
        String number = invitation.getDetailValue("CHALLENGENUMBER");
        String challenger = invitation.getDetailValue("CHALLENGER");

        ArrayList<Button> options = new ArrayList<>();
        options.add(new Button(event -> {
            closeInvitation();
            requestMatch(() -> {
                boolean accepted = client.acceptChallenge(number);
                client.forgetInvitation(number);
                return accepted;
            }, "Challenge accepted. Waiting for a match.");
        }, "Accept"));
        options.add(new Button(event -> declineInvitation(number), "Decline"));

        JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this), "Incoming challenge");
        dialog.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                declineInvitation(number);
            }
        });

        dialog.setContentPane(new OptionMenu(options, challenger + " challenged you"));
        dialog.setMinimumSize(new Dimension(380, 240));
        dialog.pack();
        dialog.setLocationRelativeTo(this);

        invitationPopup = dialog;
        displayedInvitation = number;
        updateButtons();
        dialog.setVisible(true);
    }

    private void declineInvitation(String number) {
        client.forgetInvitation(number);
        closeInvitation();
        updateButtons();
    }

    private void closeInvitation() {
        if (invitationPopup != null) {
            invitationPopup.dispose();
            invitationPopup = null;
            displayedInvitation = null;
        }
    }

    private void requestMatch(Callable<Boolean> request, String successMessage) {
        boolean alreadyWaiting = waitingForMatch;
        waitingForMatch = true;
        status.setText("Contacting the server");

        runRequest(request, ok -> {
            waitingForMatch = ok || alreadyWaiting;
            if (ok) {
                status.setText(successMessage);
            } else {
                status.setText("This challenge is no longer available.");
            }
        });
    }

    private <T> void runRequest(Callable<T> request, Consumer<T> onSuccess) {
        busy = true;
        updateButtons();

        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return request.call();
            }

            @Override
            protected void done() {
                if (closed) {
                    return;
                }

                busy = false;
                try {
                    onSuccess.accept(get());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e) {
                    status.setText("Server request failed.");
                }

                updateLobby();
                updateButtons();
            }
        }.execute();
    }

    private void updateLobby() {
        if (closed || openingGame) {
            return;
        }

        if (!client.connected()) {
            timer.stop();
            closeInvitation();
            status.setText("Connection lost. Log in again to play online.");
            updateButtons();
            return;
        }

        if (busy) {
            return;
        }

        if (client.hasChallengeMatch(builder.getGameName())) {
            openingGame = true;
            timer.stop();
            closeInvitation();

            builder.setMode(GameMode.ONLINE);
            builder.addPlayer(builder.getPlayerOptions().get(0));
            builder.useChallengeClient(client);

            PageManager.getInstance().setCurrentPage(
                    new BasePage(new GamePage<>(builder)));
            return;
        }

        List<ServerMessage> invitations = client.getInvitations(builder.getGameName());

        if (displayedInvitation != null && invitations.stream().noneMatch(invitation ->
                displayedInvitation.equals(invitation.getDetailValue("CHALLENGENUMBER")))) {
            closeInvitation();
            updateButtons();
        }

        if (invitationPopup == null && !invitations.isEmpty()) {
            showInvitation(invitations.get(0));
        }
    }

    private void updateButtons() {
        boolean ready = !busy && !closed && !openingGame && !waitingForMatch
                && invitationPopup == null && client.connected();

        findMatch.setEnabled(ready);
        if (waitingForMatch) {
            challengePlayer.setText("Back to players");
            challengePlayer.setEnabled(!busy && !closed && !openingGame
                    && invitationPopup == null && client.connected());
        } else {
            challengePlayer.setText("Challenge player");
            challengePlayer.setEnabled(ready);
        }
        for (Button playerButton : playerButtons) {
            playerButton.setEnabled(ready);
        }
    }

    @Override
    public void createCLI() {
        System.out.println("Online invitations are available in the desktop interface.");
    }

    @Override
    public void close() {
        closed = true;
        timer.stop();
        closeInvitation();
    }
}
