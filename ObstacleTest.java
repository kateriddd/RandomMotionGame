import junit.framework.*;
import java.awt.*;


public class ObstacleTest extends TestCase {
    public void testObstacle() {
        int panelHeight = 600;
        int panelWidth = 800;
        int height = 35;
        int width = 21;

        for (int i = 0; i <= panelWidth - width; i++) {
            for (int j = 0; j <= panelHeight - height; j++) {
                Obstacle o = new Obstacle(i, j, width, height, panelHeight, panelWidth);
                Rectangle r = new Rectangle(i, j, width, height);
                assertEquals(o.getBounds(), r);
            }
        }

        try {
            Obstacle o = new Obstacle(0, -1, 100, 200, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for non negative x and y values.");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle x and y must be non-negative.", e.getMessage());
        }

        try {
            Obstacle o = new Obstacle(-1, 10, 100, 200, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for non negative x and y values.");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle x and y must be non-negative.", e.getMessage());
        }

        try {
            Obstacle o = new Obstacle(0, 10, -10, 200, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for non negative width and height values");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle width and height should be > 0.", e.getMessage());
        }

        try {
            Obstacle o = new Obstacle(0, 0, 100, -100, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for non negative width and height values");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle width and height should be > 0.", e.getMessage());
        }

        try {
            Obstacle o = new Obstacle(0, 0, 100, 900, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for out of bounds width or height.");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle dimensions out of bounds of the game panel.", e.getMessage());
        }

        try {
            Obstacle o = new Obstacle(0, 0, 900, 600, panelHeight, panelWidth);
            fail("Expected IllegalArgumentException for out of bounds width or height.");
        } catch (IllegalArgumentException e) {
            assertEquals("Obstacle dimensions out of bounds of the game panel.", e.getMessage());
        }
    }

    public void testGetBounds() {
        int panelHeight = 200;
        int panelWidth = 900;
        int height = 2;
        int width = 1;

        for (int i = 0; i <= panelWidth - width; i++) {
            for (int j = 0; j <= panelHeight - height; j++) {
                Obstacle o = new Obstacle(i, j, width, height, panelHeight, panelWidth);
                Rectangle r = new Rectangle(i, j, width, height);
                assertEquals(o.getBounds(), r);
            }
        }
    }
}
