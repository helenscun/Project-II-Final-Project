import java.awt.Rectangle;

/** Never moves. Type D's "original behavior" when it is not selected. */
public class StationaryStrategy implements MovementStrategy {
    @Override
    public Direction nextDirection(GameObject obj, Rectangle world) {
        return Direction.NONE;
    }
}
