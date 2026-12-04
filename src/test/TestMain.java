package test;

public class TestMain {
    public static void main(String[] args) {
        App app = new App();
        app.run();
    }
}

//    private static JFrame frame;
//
//    private enum UserAction {
//        START,
//        SETTINGS
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            createGUI();
//        });
//    }
//
//    private static void createGUI() {
//
//        frame = new JFrame("Game app.App");
//
//        JButton settingsBtn = new JButton("Settings");
//        JButton startBtn = new JButton("Start");
//
//        frame.setLayout(new FlowLayout());
//
//        settingsBtn.addActionListener(e -> {
//            handleUserAction(UserAction.SETTINGS);
//        });
//
//        startBtn.addActionListener(e -> {
//            handleUserAction(UserAction.START);
//        });
//
//        frame.add(startBtn);
//        frame.add(settingsBtn);
//
//        frame.setSize(800, 800);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setLocationRelativeTo(null);
//        frame.setVisible(true);
//    }
//
//    private static void handleUserAction(UserAction action) {
//
//        switch (action) {
//
//            case START:
//                System.out.println("Starting game...");
//                frame.setBackground(Color.cyan);
//                // Start game logic here
//                break;
//
//            case SETTINGS:
//                System.out.println("Opening settings...");
//                // Settings logic here
//                break;
//        }
//    }