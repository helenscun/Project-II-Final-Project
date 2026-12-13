import java.awt.Rectangle;
import java.util.EnumSet;
import java.util.Set;

/**
 * Lets the user steer an object, but only in the directions that object is allowed
 * to travel (e.g. Type A: up/down only).
 */
public class UserControlStrategy implements MovementStrategy {
    private final Set<Direction> allowed;
    private Direction requested = Direction.NONE;

    public UserControlStrategy(Set<Direction> allowed) {
        this.allowed = EnumSet.copyOf(allowed);
    }

    public void request(Direction d) {
        if (allowed.contains(d)) {
            requested = d;
        }
    }

    /** Called when a key is released; only stops if that key was the active one. */
    public void release(Direction d) {
        if (requested == d) {
            requested = Direction.NONE;
        }
    }

    public void reset() {
        requested = Direction.NONE;
    }

    public boolean isAllowed(Direction d) {
        return allowed.contains(d);
    }

    @Override
    public Direction nextDirection(GameObject obj, Rectangle world) {
        return requested;
    }
}
