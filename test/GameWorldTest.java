import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameWorldTest {
    private GameWorld world;
    private GameObject a, b, c, d;

    @BeforeEach
    void setUp() {
        world = new GameWorld(800, 800);
        a = GameObjectFactory.create(ObjectType.A, 10, 10);
        b = GameObjectFactory.create(ObjectType.B, 100, 100);
        c = GameObjectFactory.create(ObjectType.C, 200, 200);
        d = GameObjectFactory.create(ObjectType.D, 300, 300);
        world.add(a); world.add(b); world.add(c); world.add(d);
    }

    @Test
    void firstObjectIsSelectedByDefault() {
        assertSame(a, world.getSelected());
        assertTrue(a.isSelected());
        assertFalse(b.isSelected());
    }

    @Test
    void tabSelectsNextAndWrapsAround() {
        world.selectNext(); assertSame(b, world.getSelected());
        world.selectNext(); assertSame(c, world.getSelected());
        world.selectNext(); assertSame(d, world.getSelected());
        world.selectNext(); assertSame(a, world.getSelected());
    }

    @Test
    void onlyOneObjectSelectedAtATime() {
        world.selectNext();
        int count = 0;
        for (GameObject o : world.getObjects()) if (o.isSelected()) count++;
        assertEquals(1, count);
    }

    @Test
    void emptyWorldHasNoSelection() {
        GameWorld empty = new GameWorld(100, 100);
        assertNull(empty.getSelected());
        empty.selectNext();   // must not throw
    }

    @Test
    void updateMovesAutonomousObjects() {
        world.selectNext(); world.selectNext(); world.selectNext();   // select D so A is autonomous
        int y = a.getY();
        world.update();
        assertNotEquals(y, a.getY());
    }

    @Test
    void objectListCannotBeModifiedFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> world.getObjects().clear());
    }
}
