import java.util.EnumSet;
import java.util.Random;

/** Red shape: moves up, down, left and right. */
public class Type_B_GameObject extends GameObject {
    public Type_B_GameObject(int x, int y) {
        this(x, y, new Random());
    }

    /** The Random can be supplied so tests are repeatable. */
    public Type_B_GameObject(int x, int y, Random random) {
        super(x, y, DEFAULT_VELOCITY,
              new SpriteSet("Type_B", Direction.DOWN, Direction.UP, Direction.LEFT, Direction.RIGHT),
              new WanderStrategy(random, 20, 60),
              EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
    }

    @Override
    public String getTypeName() { return "B"; }
}
