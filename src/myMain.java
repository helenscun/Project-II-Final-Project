import javax.swing.SwingUtilities;

public class myMain {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GameWorld world = new GameWorld(800, 800);

                // The first object added (type A) is selected by default.
                world.add(GameObjectFactory.create(ObjectType.A, 550, 40));
                world.add(GameObjectFactory.create(ObjectType.B, 100, 250));
                world.add(GameObjectFactory.create(ObjectType.C, 200, 450));
                world.add(GameObjectFactory.create(ObjectType.D, 350, 600));

                new GameWindow(world).show();
            }
        });
    }
}
