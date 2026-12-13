import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.JComponent;

/** VIEW: draws the world. Never changes the model. */
public class GameView extends JComponent {
    private static final long serialVersionUID = 1L;
    private static final int HIGHLIGHT_MARGIN = 2;

    private final GameWorld world;

    public GameView(GameWorld world) {
        this.world = world;
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);   // so TAB reaches our KeyListener
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (GameObject o : world.getObjects()) {
            o.getCurrentImage().paintIcon(this, g, o.getX(), o.getY());
        }

        GameObject selected = world.getSelected();
        if (selected != null) {
            Rectangle r = selected.getBounds();
            g.setColor(Color.RED);
            g.drawRect(r.x - HIGHLIGHT_MARGIN, r.y - HIGHLIGHT_MARGIN,
                       r.width + 2 * HIGHLIGHT_MARGIN, r.height + 2 * HIGHLIGHT_MARGIN);
        }
    }
}
