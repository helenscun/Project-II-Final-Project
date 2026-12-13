import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MODEL: holds all GameObjects, the size of the world and which object is selected.
 * Knows nothing about Swing windows or keyboards.
 */
public class GameWorld {
    private final List<GameObject> objects = new ArrayList<GameObject>();
    private final Rectangle bounds;
    private int selectedIndex = -1;

    public GameWorld(int width, int height) {
        bounds = new Rectangle(0, 0, width, height);
    }

    /** The first object added is selected by default. */
    public void add(GameObject object) {
        objects.add(object);
        if (selectedIndex < 0) {
            selectedIndex = 0;
            object.setSelected(true);
        }
    }

    public void update() {
        for (GameObject o : objects) {
            o.move(bounds);
        }
    }

    /** Moves the highlight to the next object, wrapping around at the end. */
    public void selectNext() {
        if (objects.isEmpty()) {
            return;
        }
        objects.get(selectedIndex).setSelected(false);
        selectedIndex = (selectedIndex + 1) % objects.size();
        objects.get(selectedIndex).setSelected(true);
    }

    public GameObject getSelected() {
        return selectedIndex < 0 ? null : objects.get(selectedIndex);
    }

    public List<GameObject> getObjects() {
        return Collections.unmodifiableList(objects);
    }

    public void setSize(int width, int height) {
        bounds.setSize(width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(bounds);
    }
}
