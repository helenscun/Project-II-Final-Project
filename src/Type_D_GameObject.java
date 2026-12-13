import java.util.EnumSet;

/** Blue dome: only moves when the user selects it and uses the arrow keys. */
public class Type_D_GameObject extends GameObject {
    public Type_D_GameObject(int x, int y) {
        super(x, y, DEFAULT_VELOCITY,
              new SpriteSet("Type_D", Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT),
              new StationaryStrategy(),
              EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
    }

    @Override
    public String getTypeName() { return "D"; }
}
