import static org.junit.jupiter.api.Assertions.*;

import java.awt.Rectangle;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GameObjectTest {
    private final Rectangle world = new Rectangle(0, 0, 800, 800);

    @Test
    void typeAOnlyMovesVertically() {
        Type_A_GameObject a = new Type_A_GameObject(300, 100);
        for (int i = 0; i < 50; i++) a.move(world);
        assertEquals(300, a.getX());
        assertNotEquals(100, a.getY());
    }

    @Test
    void typeCOnlyMovesHorizontally() {
        Type_C_GameObject c = new Type_C_GameObject(100, 300);
        for (int i = 0; i < 50; i++) c.move(world);
        assertEquals(300, c.getY());
        assertNotEquals(100, c.getX());
    }

    @Test
    void typeABouncesOffBottomWall() {
        Type_A_GameObject a = new Type_A_GameObject(300, 0);
        a.setY(world.height - a.getHeight());
        int before = a.getY();
        a.move(world);
        assertTrue(a.getY() < before);
        assertEquals(Direction.UP, a.getDirection());
    }

    @Test
    void typeBStaysInsideWorld() {
        Type_B_GameObject b = new Type_B_GameObject(100, 100, new Random(42));
        for (int i = 0; i < 5000; i++) {
            b.move(world);
            assertTrue(b.getX() >= 0 && b.getX() + b.getWidth() <= world.width);
            assertTrue(b.getY() >= 0 && b.getY() + b.getHeight() <= world.height);
        }
    }

    @Test
    void typeDIsStationaryWhenNotSelected() {
        Type_D_GameObject d = new Type_D_GameObject(200, 200);
        for (int i = 0; i < 20; i++) d.move(world);
        assertEquals(200, d.getX());
        assertEquals(200, d.getY());
    }

    @Test
    void selectedTypeDMovesInAnyDirection() {
        Type_D_GameObject d = new Type_D_GameObject(200, 200);
        d.setSelected(true);
        d.steer(Direction.RIGHT);
        d.move(world);
        assertEquals(200 + d.getVelocity(), d.getX());
        d.release(Direction.RIGHT);
        d.steer(Direction.UP);
        d.move(world);
        assertEquals(200 - d.getVelocity(), d.getY());
    }

    @Test
    void movingRightShowsTheRightFacingImage() {
        Type_D_GameObject d = new Type_D_GameObject(200, 200);
        d.setSelected(true);
        d.steer(Direction.RIGHT);
        d.move(world);
        assertEquals(Direction.RIGHT, d.getFacing());
    }

    @Test
    void selectedTypeAIgnoresHorizontalKeys() {
        Type_A_GameObject a = new Type_A_GameObject(300, 300);
        a.setSelected(true);
        a.steer(Direction.LEFT);
        a.move(world);
        assertEquals(300, a.getX());
        assertEquals(300, a.getY());
    }

    @Test
    void selectedTypeCIgnoresVerticalKeys() {
        Type_C_GameObject c = new Type_C_GameObject(300, 300);
        c.setSelected(true);
        c.steer(Direction.UP);
        c.move(world);
        assertEquals(300, c.getY());
    }

    @Test
    void selectedObjectStopsWhenKeyReleased() {
        Type_A_GameObject a = new Type_A_GameObject(300, 300);
        a.setSelected(true);
        a.steer(Direction.UP);
        a.release(Direction.UP);
        a.move(world);
        assertEquals(300, a.getY());
    }

    @Test
    void deselectedObjectReturnsToOriginalBehavior() {
        Type_A_GameObject a = new Type_A_GameObject(300, 300);
        a.setSelected(true);
        a.steer(Direction.UP);
        a.setSelected(false);
        a.move(world);
        assertEquals(300 + a.getVelocity(), a.getY());   // back to moving down on its own
    }

    @Test
    void userControlledObjectCannotLeaveWorld() {
        Type_D_GameObject d = new Type_D_GameObject(0, 0);
        d.setSelected(true);
        d.steer(Direction.LEFT);
        d.move(world);
        assertEquals(0, d.getX());
        d.release(Direction.LEFT);
        d.steer(Direction.UP);
        d.move(world);
        assertEquals(0, d.getY());
    }

    @Test
    void negativeVelocityRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Type_A_GameObject(0, 0).setVelocity(-1));
    }
}
