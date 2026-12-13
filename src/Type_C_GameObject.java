import java.util.EnumSet;

/** Purple triangle: moves left and right. */
public class Type_C_GameObject extends GameObject {
    public Type_C_GameObject(int x, int y) {
        super(x, y, DEFAULT_VELOCITY,
              new SpriteSet("Type_C", Direction.RIGHT, Direction.LEFT),
              new BounceStrategy(Direction.RIGHT),
              EnumSet.of(Direction.LEFT, Direction.RIGHT));
    }

    @Override
    public String getTypeName() { return "C"; }
}
