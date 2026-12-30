package app.uiPages;

import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.net.InetSocketAddress;
import java.net.Socket;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

import app.App;
import app.network.Client;
import app.network.Session;
import app.uiPages.context.Page;
import app.uiPages.context.PageManager;
import app.uiPages.context.widgets.Button;
import app.util.Config;

public class LoginPage extends Page {
    private JTextField nameField;
    private JTextField ipField;
    private JTextField portField;

    private JButton onlineButton;
    private JButton offlineButton;

    private JLabel statusLabel;

    private volatile boolean closed = false;

    @Override
    public String toString() {
        return "Login page";
    }

    @Override
    public void createSwingUi() {
        setBackground(Config.BACKGROUND_COLOR);
        setLayout(new GridBagLayout());

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));

        panel.setBackground(Config.SURFACE_COLOR);

        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Title
        JLabel title = createLabel("Play online");
        title.setFont(Config.MEDIUM_FONT);

        panel.add(title);

        // Username
        panel.add(createLabel("Player name"));

        nameField = new JTextField(25);
        panel.add(nameField);

        // IP address
        panel.add(createLabel("Server IP"));

        ipField = new JTextField(Config.ONLINEIP);
        panel.add(ipField);

        // Port
        panel.add(createLabel("Port"));

        portField = new JTextField(String.valueOf(Config.ONLINEPORT));

        panel.add(portField);

        // Status
        statusLabel = createLabel(" ");
        statusLabel.setForeground(Config.WARNING_COLOR);

        panel.add(statusLabel);

        onlineButton = new Button(event -> login(), "Play online");
        onlineButton.setFont(Config.MEDIUM_FONT.deriveFont(14f));
        onlineButton.setBackground(Config.ACCENT_COLOR);
        onlineButton.setForeground(Config.BACKGROUND_COLOR);
        panel.add(onlineButton);

        offlineButton = new Button(event -> playOffline(), "Play offline");
        offlineButton.setFont(onlineButton.getFont());
        panel.add(offlineButton);

        Button exitButton = new Button(event -> App.close(), "Exit");
        exitButton.setFont(onlineButton.getFont());
        panel.add(exitButton);

        add(panel);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Config.FOREGROUND_COLOR);
        return label;
    }

    private void playOffline() {
        Session.logout();
        PageManager manager = PageManager.getInstance();
        manager.setCurrentPage(new MainPage());
    }

    private void login() {
        if (Session.online()) {
            Session.logout();
        }
        String name = nameField.getText().trim();
        String ip = ipField.getText().trim();
        int port;

        // Validate username
        if (name.isBlank() || name.matches(".*\\s.*")) {
            statusLabel.setText("Enter a player name without spaces.");
            return;
        }

        // Validate IP
        if (ip.isBlank()) {
            statusLabel.setText("Enter a server IP address.");
            return;
        }

        // Validate port
        try {
            port = Integer.parseInt(portField.getText().trim());

            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Enter a port between 1 and 65535.");
            return;
        }
        onlineButton.setEnabled(false);
        statusLabel.setText("Connecting");

        SwingWorker<Client, Void> worker = new SwingWorker<Client, Void>() {

                    @Override
                    protected Client doInBackground()
                            throws Exception {
                        Socket socket = new Socket();

                        try {
                            socket.connect(new InetSocketAddress(ip, port), 4000);
                            Client client = new Client(socket);
                            client.setName(name);

                            // Send login command to the server
                            if (client.login() && client.connected()) {
                                return client;
                            }
                            client.close();

                            return null;

                        } catch (Exception e) {
                            socket.close();
                            throw e;
                        }
                    }

                    @Override
                    protected void done() {
                        onlineButton.setEnabled(true);

                        try {
                            Client client = get();
                            if (client == null) {
                                statusLabel.setText("Login failed. Try another name.");
                                return;
                            }

                            if (closed) {
                                client.close();
                                return;
                            }

                            // Save the logged in client
                            Session.start(client);
                            PageManager manager = PageManager.getInstance();
                            manager.setCurrentPage(new MainPage());

                        } catch (Exception e) {
                            statusLabel.setText("Could not connect to the server.");
                        }
                    }
                };
        worker.execute();
    }

    @Override
    public void createCLI() {
        PageManager.getInstance().setCurrentPage(new MainPage());
    }

    @Override
    public void close() {
        closed = true;
    }
}
