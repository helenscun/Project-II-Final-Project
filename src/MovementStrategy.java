import java.awt.Rectangle;

/**
 * STRATEGY PATTERN - the abstraction for "how does an object decide where to go next".
 * GameObject only ever talks to this interface (polymorphism).
 */
public interface MovementStrategy {
    Direction nextDirection(GameObject obj, Rectangle world);
}
