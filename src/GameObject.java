import java.awt.Rectangle;
import java.util.Set;
import javax.swing.Icon;

/**
 * MODEL: the abstract parent of every animated object.
 * It owns the shared state (position, velocity, direction, images) and the shared
 * behavior (move, clamp to the world). What differs between types is supplied by
 * the subclass through the constructor: images, autonomous strategy, allowed directions.
 */
public abstract class GameObject {
    protected static final int DEFAULT_VELOCITY = 5;

    private int x;
    private int y;
    private int velocity;
    private Direction direction = Direction.NONE;
    private Direction facing;
    private boolean selected;

    private final SpriteSet sprites;
    private final MovementStrategy autonomousStrategy;   // original behavior
    private final UserControlStrategy userStrategy;      // used while selected

    protected GameObject(int x, int y, int velocity, SpriteSet sprites,
                         MovementStrategy autonomousStrategy, Set<Direction> allowedDirections) {
        this.x = x;
        this.y = y;
        setVelocity(velocity);
        this.sprites = sprites;
        this.facing = sprites.getDefaultFacing();
        this.autonomousStrategy = autonomousStrategy;
        this.userStrategy = new UserControlStrategy(allowedDirections);
    }

    public abstract String getTypeName();

    /** One tick of the game loop. */
    public void move(Rectangle world) {
        MovementStrategy strategy = selected ? userStrategy : autonomousStrategy;
        direction = strategy.nextDirection(this, world);
        if (direction != Direction.NONE && sprites.supports(direction)) {
            facing = direction;
        }
        x = clamp(x + direction.getDx() * velocity, world.x, world.x + world.width - getWidth());
        y = clamp(y + direction.getDy() * velocity, world.y, world.y + world.height - getHeight());
    }

    private static int clamp(int value, int low, int high) {
        return Math.max(low, Math.min(value, high));
    }

    public boolean isAtEdge(Direction d, Rectangle world) {
        switch (d) {
            case UP:    return y <= world.y;
            case DOWN:  return y + getHeight() >= world.y + world.height;
            case LEFT:  return x <= world.x;
            case RIGHT: return x + getWidth() >= world.x + world.width;
            default:    return false;
        }
    }

    // ---- user control (called by the controller) ----
    public void steer(Direction d)   { userStrategy.request(d); }
    public void release(Direction d) { userStrategy.release(d); }

    public boolean isSelected() { return selected; }

    public void setSelected(boolean selected) {
        this.selected = selected;
        if (!selected) {
            userStrategy.reset();
        }
    }

    // ---- getters / setters ----
    public Icon getCurrentImage() { return sprites.get(facing); }
    public int getWidth()  { return getCurrentImage().getIconWidth(); }
    public int getHeight() { return getCurrentImage().getIconHeight(); }
    public Rectangle getBounds() { return new Rectangle(x, y, getWidth(), getHeight()); }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getVelocity() { return velocity; }
    public void setVelocity(int velocity) {
        if (velocity < 0) {
            throw new IllegalArgumentException("Velocity cannot be negative");
        }
        this.velocity = velocity;
    }

    public Direction getDirection() { return direction; }
    public Direction getFacing() { return facing; }
}
