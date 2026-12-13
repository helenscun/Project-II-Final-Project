/**
 * FACTORY PATTERN - the rest of the program asks for an ObjectType and receives a
 * GameObject; it never needs to know which concrete subclass was built.
 */
public final class GameObjectFactory {
    private GameObjectFactory() { }

    public static GameObject create(ObjectType type, int x, int y) {
        switch (type) {
            case A: return new Type_A_GameObject(x, y);
            case B: return new Type_B_GameObject(x, y);
            case C: return new Type_C_GameObject(x, y);
            case D: return new Type_D_GameObject(x, y);
            default: throw new IllegalArgumentException("Unknown type " + type);
        }
    }
}
