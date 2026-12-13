import java.awt.event.KeyEvent;

/** Utility class: the keyboard controls (shared constants, so static is appropriate). */
public final class KeyBindings {
    public static final int SELECT_NEXT_KEY = KeyEvent.VK_TAB;

    private KeyBindings() { }

    public static Direction directionFor(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:    return Direction.UP;
            case KeyEvent.VK_DOWN:  return Direction.DOWN;
            case KeyEvent.VK_LEFT:  return Direction.LEFT;
            case KeyEvent.VK_RIGHT: return Direction.RIGHT;
            default:                return Direction.NONE;
        }
    }
}
