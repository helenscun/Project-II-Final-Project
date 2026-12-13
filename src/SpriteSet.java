import java.awt.MediaTracker;
import java.util.EnumMap;
import java.util.Map;
import javax.swing.Icon;
import javax.swing.ImageIcon;

/** Loads and stores the images of one GameObject type, one per facing direction. */
public class SpriteSet {
    private static final String IMAGE_FOLDER = "images/";

    private final Map<Direction, Icon> icons = new EnumMap<Direction, Icon>(Direction.class);
    private final Direction defaultFacing;

    /** The first direction listed is the one the object faces initially. */
    public SpriteSet(String typePrefix, Direction... facings) {
        if (facings.length == 0) {
            throw new IllegalArgumentException("At least one facing is required");
        }
        for (Direction d : facings) {
            icons.put(d, load(typePrefix, d));
        }
        defaultFacing = facings[0];
    }

    private static Icon load(String typePrefix, Direction d) {
        String path = IMAGE_FOLDER + typePrefix + "_" + fileSuffix(d) + ".png";
        ImageIcon icon = new ImageIcon(path);
        if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
            throw new IllegalStateException("Could not load image: " + path);
        }
        return icon;
    }

    /**
     * NOTE: in the provided .png files the names for left and right are the
     * reverse of the way the shapes point. The file "Type_C_Left.png" shows a
     * triangle pointing RIGHT, so it is the picture for an object moving right.
     */
    static String fileSuffix(Direction d) {
        switch (d) {
            case UP:    return "Up";
            case DOWN:  return "Down";
            case RIGHT: return "Left";
            case LEFT:  return "Right";
            default: throw new IllegalArgumentException("No image for " + d);
        }
    }

    public boolean supports(Direction d) {
        return icons.containsKey(d);
    }

    public Icon get(Direction d) {
        return icons.get(d);
    }

    public Direction getDefaultFacing() {
        return defaultFacing;
    }
}
