import javax.swing.JFrame;

/** Builds the application window and wires model, view and controller together. */
public class GameWindow {
    private final JFrame frame;
    private final GameView view;
    private final GameController controller;

    public GameWindow(GameWorld world) {
        view = new GameView(world);
        controller = new GameController(world, view);

        frame = new JFrame("Game World");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
    }

    public void show() {
        frame.setVisible(true);
        view.requestFocusInWindow();
        controller.start();
    }
}
