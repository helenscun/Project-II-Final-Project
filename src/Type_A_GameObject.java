import java.util.EnumSet;

/** Yellow triangle: moves up and down. */
public class Type_A_GameObject extends GameObject {
    public Type_A_GameObject(int x, int y) {
        super(x, y, DEFAULT_VELOCITY,
              new SpriteSet("Type_A", Direction.DOWN, Direction.UP),
              new BounceStrategy(Direction.DOWN),
              EnumSet.of(Direction.UP, Direction.DOWN));
    }

    @Override
    public String getTypeName() { return "A"; }
}
