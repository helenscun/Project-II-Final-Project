import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Keeps a heading for a random number of ticks, then picks a new one (Type B). */
public class WanderStrategy implements MovementStrategy {
    private final Random random;
    private final int minTicks;
    private final int maxTicks;
    private Direction heading = Direction.NONE;
    private int ticksLeft = 0;

    public WanderStrategy(Random random, int minTicks, int maxTicks) {
        if (minTicks < 1 || maxTicks < minTicks) {
            throw new IllegalArgumentException("Invalid tick range");
        }
        this.random = random;
        this.minTicks = minTicks;
        this.maxTicks = maxTicks;
    }

    @Override
    public Direction nextDirection(GameObject obj, Rectangle world) {
        if (ticksLeft <= 0 || heading == Direction.NONE || obj.isAtEdge(heading, world)) {
            pickNewHeading(obj, world);
        }
        ticksLeft--;
        return heading;
    }

    private void pickNewHeading(GameObject obj, Rectangle world) {
        List<Direction> options = new ArrayList<Direction>();
        for (Direction d : Direction.moving()) {
            if (d != heading && !obj.isAtEdge(d, world)) {
                options.add(d);
            }
        }
        if (options.isEmpty()) {
            heading = Direction.NONE;
            ticksLeft = 1;
            return;
        }
        heading = options.get(random.nextInt(options.size()));
        ticksLeft = minTicks + random.nextInt(maxTicks - minTicks + 1);
    }
}
