/**
 * The directions a GameObject can travel in.
 * An enum (instead of int constants) gives type safety and lets each direction
 * carry its own x/y step, so no switch statements are needed to move objects.
 */
public enum Direction {
    NONE(0, 0), UP(0, -1), LEFT(-1, 0), DOWN(0, 1), RIGHT(1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }

    public Direction opposite() {
        switch (this) {
            case UP:    return DOWN;
            case DOWN:  return UP;
            case LEFT:  return RIGHT;
            case RIGHT: return LEFT;
            default:    return NONE;
        }
    }

    /** The four real directions (everything except NONE). */
    public static Direction[] moving() {
        return new Direction[] { UP, LEFT, DOWN, RIGHT };
    }
}
