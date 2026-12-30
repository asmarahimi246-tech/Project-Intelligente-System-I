package app.network;

public final class Session {
    private static volatile Client current;

    private Session() {}

    public static boolean online() {
        return current != null;
    }

    public static Client client() {
        return current;
    }

    public static boolean expired() {
        Client client = current;
        return client != null && !client.connected();
    }

    public static synchronized void start(Client client) {
        current = client;
    }

    public static synchronized void logout() {
        logout(current);
    }

    public static synchronized void logout(Client client) {
        if (client != null && current == client) {
            current = null;
            client.close();
        }
    }
}
