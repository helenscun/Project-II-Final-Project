import java.awt.Rectangle;

/** Travels in one direction and reverses when it reaches a wall (Types A and C). */
public class BounceStrategy implements MovementStrategy {
    private Direction heading;

    public BounceStrategy(Direction initialHeading) {
        if (initialHeading == Direction.NONE) {
            throw new IllegalArgumentException("A bouncing object needs a direction");
        }
        this.heading = initialHeading;
    }

    @Override
    public Direction nextDirection(GameObject obj, Rectangle world) {
        if (obj.isAtEdge(heading, world)) {
            heading = heading.opposite();
        }
        return heading;
    }
}
