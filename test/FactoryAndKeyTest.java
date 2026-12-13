import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;
import org.junit.jupiter.api.Test;

class FactoryAndKeyTest {
    @Test
    void factoryBuildsTheRightSubclass() {
        assertTrue(GameObjectFactory.create(ObjectType.A, 0, 0) instanceof Type_A_GameObject);
        assertTrue(GameObjectFactory.create(ObjectType.B, 0, 0) instanceof Type_B_GameObject);
        assertTrue(GameObjectFactory.create(ObjectType.C, 0, 0) instanceof Type_C_GameObject);
        assertTrue(GameObjectFactory.create(ObjectType.D, 0, 0) instanceof Type_D_GameObject);
    }

    @Test
    void arrowKeysMapToDirections() {
        assertEquals(Direction.UP, KeyBindings.directionFor(KeyEvent.VK_UP));
        assertEquals(Direction.DOWN, KeyBindings.directionFor(KeyEvent.VK_DOWN));
        assertEquals(Direction.LEFT, KeyBindings.directionFor(KeyEvent.VK_LEFT));
        assertEquals(Direction.RIGHT, KeyBindings.directionFor(KeyEvent.VK_RIGHT));
        assertEquals(Direction.NONE, KeyBindings.directionFor(KeyEvent.VK_A));
    }

    @Test
    void oppositeDirections() {
        assertEquals(Direction.DOWN, Direction.UP.opposite());
        assertEquals(Direction.RIGHT, Direction.LEFT.opposite());
        assertEquals(Direction.NONE, Direction.NONE.opposite());
    }
}
