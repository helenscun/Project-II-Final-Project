import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.Timer;

/** CONTROLLER: runs the game loop and turns key presses into model changes. */
public class GameController implements ActionListener, KeyListener {
    private static final int TICK_MILLIS = 25;

    private final GameWorld world;
    private final GameView view;
    private final Timer timer;

    public GameController(GameWorld world, GameView view) {
        this.world = world;
        this.view = view;
        this.timer = new Timer(TICK_MILLIS, this);
        view.addKeyListener(this);
    }

    public void start() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            world.setSize(view.getWidth(), view.getHeight());
        }
        world.update();
        view.repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Direction d = KeyBindings.directionFor(e.getKeyCode());
        GameObject selected = world.getSelected();
        if (d != Direction.NONE && selected != null) {
            selected.steer(d);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyBindings.SELECT_NEXT_KEY) {
            world.selectNext();
            return;
        }
        Direction d = KeyBindings.directionFor(e.getKeyCode());
        GameObject selected = world.getSelected();
        if (d != Direction.NONE && selected != null) {
            selected.release(d);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) { }
}
