import junit.framework.*;
import java.awt.*;
import java.util.*;


public class AvatarTest extends TestCase {

    public void testAvatar() {
        Avatar avatar = new Avatar(500, 300, 20, "randommotion", 800, 600);
        assertEquals(500, avatar.getX());
        assertEquals(300, avatar.getY());

        Avatar avatar2 = new Avatar(324, 210, 20, "randomlinear", 800, 600);
        assertEquals(324, avatar2.getX());
        assertEquals(210, avatar2.getY());

        Avatar avatar3 = new Avatar(0, 0, 20, "randommotion", 800, 600);
        assertEquals(0, avatar3.getX());
        assertEquals(0, avatar3.getY());

        Avatar avatar4 = new Avatar(10, 0, 50, "randomlinear", 300, 200);
        assertEquals(10, avatar4.getX());
        assertEquals(0, avatar4.getY());

        Avatar avatar5 = new Avatar(250, 150, 50, "randomlinear", 300, 200);
        assertEquals(250, avatar5.getX());
        assertEquals(150, avatar5.getY());

        try {
            new Avatar(-1, 10, 20, "randomlinear", 800, 600);
            fail("Expected IllegalArgumentException for negative x");
        } catch (IllegalArgumentException e) {
            assertEquals("Avatar size and position must be non-negative.", e.getMessage());
        }

        try {
            new Avatar(21, -35, 20, "randommotion", 500, 600);
            fail("Expected IllegalArgumentException for negative y");
        } catch (IllegalArgumentException e) {
            assertEquals("Avatar size and position must be non-negative.", e.getMessage());
        }

        try {
            new Avatar(234, 1240, -20, "randomlinear", 800, 600);
            fail("Expected IllegalArgumentException for negative size");
        } catch (IllegalArgumentException e) {
            assertEquals("Avatar size and position must be non-negative.", e.getMessage());
        }

        try {
            new Avatar(234, 1240, 20, "randomlinear", 400, 500);
            fail("Expected IllegalArgumentException for avatar out of the panel bounds");
        } catch (IllegalArgumentException e) {
            assertEquals("The avatar is out of bounds of the game panel.", e.getMessage());
        }

        try {
            new Avatar(245, 34, 20, "randommotion", 100, 500);
            fail("Expected IllegalArgumentException for avatar out of the panel bounds");
        } catch (IllegalArgumentException e) {
            assertEquals("The avatar is out of bounds of the game panel.", e.getMessage());
        }

        try {
            new Avatar(234, 140, 500, "randomlinear", 400, 500);
            fail("Expected IllegalArgumentException for size too big");
        } catch (IllegalArgumentException e) {
            assertEquals("Avatar size too big for the game panel.", e.getMessage());
        }

        try {
            new Avatar(234, 140, 500, "random", 400, 500);
            fail("Expected IllegalArgumentException for invalid motion type");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid motion type.", e.getMessage());
        }
    }

    public void testGetX() {
        int size = 10;
        int panelWidth = 300;
        for (int i = 0; i < panelWidth - size; i++) {
            Avatar avatar = new Avatar(i, 30, size, "randommotion", panelWidth, 600);
            assertEquals(i, avatar.getX());
        }

        size = 53;
        panelWidth = 200;
        for (int i = 0; i < panelWidth - size; i++) {
            Avatar avatar = new Avatar(i, 0, size, "randomlinear", panelWidth, 400);
            assertEquals(i, avatar.getX());
        }
    }

    public void testGetY() {
        int size = 20;
        int panelHeight = 500;
        for (int i = 0; i < panelHeight - size; i++) {
            Avatar avatar = new Avatar(20, i, size, "randommotion", 800, panelHeight);
            assertEquals(i, avatar.getY());
        }

        size = 10;
        panelHeight = 300;
        for (int i = 0; i < panelHeight - size; i++) {
            Avatar avatar = new Avatar(20, i, size, "randomlinear", 400, panelHeight);
            assertEquals(i, avatar.getY());
        }
    }

    public void testIsInBounds() {
        int size = 20;
        int panelHeight = 600;
        int panelWidth = 800;
        for (int i = 0; i < panelWidth - size; i++) {
            for (int j = 0; j < panelHeight - size; j++) {
                Avatar avatar = new Avatar(i, j, size, "randommotion", panelWidth, panelHeight);
                assertTrue(avatar.isInBounds(i, j, panelWidth, panelHeight));
            }
        }

        Avatar avatar = new Avatar(50, 50, 20, "randommotion", 800, 600);
        assertFalse(avatar.isInBounds(780, 653, 800, 600));  //part of the obstacle out of panel on y axis
        assertFalse(avatar.isInBounds(9000, 500, 800, 600)); //x too big
        assertFalse(avatar.isInBounds(800, 600, 800, 600));  //part of the obstacle out of panel on both axis
        assertFalse(avatar.isInBounds(50, -1, 800, 600));    //negative y
        assertFalse(avatar.isInBounds(-45, 1, 800, 600));    //negative x
        assertFalse(avatar.isInBounds(790, 590, 800, 600));  //part of the obstacle out of panel
    }

    public void testCollides() {
        int panelWidth = 600;
        int panelHeight = 800;
        int size = 20;

        //TEST: ONLY ONE (THE CURRENT) AVATAR IN THE ARRAY
        Avatar aSingle = new Avatar(0, 0, size, "randommotion", panelWidth, panelHeight);
        Avatar[] avatarSingle = new Avatar[]{aSingle};
        assertFalse(aSingle.collides(0, 0, avatarSingle)); // Should not collide with itself

        //TEST: MULTIPLE AVATARS IN THE ARRAY, WITH ONE NULL ENTRY
        Avatar[] avatars = new Avatar[]{
                new Avatar(50, 50, size, "randommotion", panelWidth, panelHeight),
                new Avatar(100, 100, size, "randomlinear", panelWidth, panelHeight),
                null,
                new Avatar(0, 0, size, "randommotion", panelWidth, panelHeight)
        };

        for (int i = 0; i <= panelWidth - size; i++) {
            for (int j = 0; j <= panelHeight - size; j++) {
                Avatar avatar = new Avatar(i, j, size, "randomlinear", panelWidth, panelHeight);
                boolean pred = false;
                for (Avatar a : avatars) {
                    if (a == null) continue;
                    if (a == avatar) continue;
                    if (Math.abs(a.getX() - i) < size && Math.abs(a.getY() - j) < size) {
                        pred = true;
                        break;
                    }
                }
                assertEquals(pred, avatar.collides(i, j, avatars));
            }
        }
    }

    public void testIsInObstacle() {
        int size = 15;
        int panelWidth = 300;
        int panelHeight = 432;
        Avatar avatar = new Avatar(0, 0, size, "randommotion", panelWidth, panelHeight);
        ArrayList<Obstacle> emptyList = new ArrayList<>();

        assertFalse(avatar.isInObstacle(10, 10, null)); //null obstacle, not in obstacle
        assertFalse(avatar.isInObstacle(10, 10, emptyList)); //no obstacles, not in obstacle

        //SINGLE OBSTACLE TEST
        ArrayList<Obstacle> singleObs = new ArrayList<>();
        singleObs.add(new Obstacle(120, 0, 20, 120, panelHeight, panelWidth));

        for (int i = 0; i <= panelWidth - size; i++) {
            for (int j = 0; j <= panelHeight - size; j++) {
                Rectangle r = new Rectangle(i, j, size, size);
                boolean pred = r.intersects(singleObs.get(0).getBounds());
                Avatar avatar2 = new Avatar(i, j, size, "randommotion", panelWidth, panelHeight);
                assertEquals(pred, avatar2.isInObstacle(i, j, singleObs));
            }
        }

        //MULTIPLE OBSTACLES TEST
        ArrayList<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(new Obstacle(100, 150, 100, 200, panelHeight, panelWidth));
        obstacles.add(new Obstacle(23, 120, 150, 100, panelHeight, panelWidth));
        obstacles.add(new Obstacle(0, 0, 80, 80, panelHeight, panelWidth));

        for (int i = 0; i <= panelWidth - size; i++) {
            for (int j = 0; j <= panelHeight - size; j++) {
                Rectangle r = new Rectangle(i, j, size, size);
                boolean pred = false;
                for (Obstacle o : obstacles) {
                    if (r.intersects(o.getBounds())) {
                        pred = true;
                        break;
                    }
                }
                Avatar avatar3 = new Avatar(i, j, size, "randomlinear", panelWidth, panelHeight);
                assertEquals(pred, avatar3.isInObstacle(i, j, obstacles));
            }
        }
    }

    public void testMove() {
        int panelWidth = 800;
        int panelHeight = 600;
        int size = 20;

        Avatar[] avatars = new Avatar[3];
        for (int i = 0; i < avatars.length; i++) {
            avatars[i] = new Avatar(i * size, i * size, size, "randommotion", panelWidth, panelHeight);
        }

        // Valid panel size, should behave normally
        avatars[0].move(panelWidth, panelHeight, new ArrayList<>(), avatars);

        //Panel dimension too small to contain all avatars
        try {
            avatars[0].move(10, 10, new ArrayList<>(), avatars);
            fail("Expected IllegalArgumentException for too small panel");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid GamePanel dimensions, too small for the avatars to move.", e.getMessage());
        }

        // test randomLinear and randommont valid motionTypes
        Avatar linearAvatar = new Avatar(0, 0, size, "randomlinear", panelWidth, panelHeight);
        linearAvatar.move(panelWidth, panelHeight, new ArrayList<>(), new Avatar[]{linearAvatar});
        Avatar randomAvatar = new Avatar(0, 0, size, "randommotion", panelWidth, panelHeight);
        randomAvatar.move(panelWidth, panelHeight, new ArrayList<>(), new Avatar[]{randomAvatar});
    }

    public void testRandomMotion() {
        int panelWidth = 200;
        int panelHeight = 100;
        int size = 5;
        ArrayList<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(new Obstacle(21, 23, 13, 13, panelHeight, panelWidth));
        obstacles.add(new Obstacle(0, 0, 21, 40, panelHeight, panelWidth));

        Avatar avatar1 = new Avatar(100, 24, size, "randommotion", panelWidth, panelHeight);
        Avatar avatar2 = new Avatar(12, 31, size, "randommotion", panelWidth, panelHeight);
        Avatar[] avatars = {avatar1, avatar2};

        for (int i = 0; i < size; i++) {
            avatar1.randomMotion(panelWidth, panelHeight, obstacles, avatars);

            //Verify it stays inside panel bounds
            assertTrue(avatar1.getX() >= 0 && avatar1.getX() <= panelWidth - size);
            assertTrue(avatar1.getY() >= 0 && avatar1.getY() <= panelHeight - size);

            // Check it doesn't go inside an obstacle
            assertFalse(avatar1.isInObstacle(avatar1.getX(), avatar1.getY(), obstacles));

            // Check it doesn't collide with another avatar
            assertFalse(avatar1.collides(avatar1.getX(), avatar1.getY(), new Avatar[]{avatar1, avatar2}));

            //Verify it doesn't collides with avatars
            assertFalse(Math.abs(avatar1.getX() - avatar2.getX()) < size && Math.abs(avatar1.getY() - avatar2.getY()) < size);
        }

    }

    public void testRandomLinear() {
        int panelWidth = 500;
        int panelHeight = 500;
        int size = 17;
        ArrayList<Obstacle> obstacles = new ArrayList<>();
        obstacles.add(new Obstacle(20, 20, 20, 20, panelHeight, panelWidth));
        obstacles.add(new Obstacle(0, 220, 1, 40, panelHeight, panelWidth));

        Avatar avatar1 = new Avatar(0, 0, size, "randomlinear", panelWidth, panelHeight);
        Avatar avatar2 = new Avatar(60, 210, size, "randomlinear", panelWidth, panelHeight);
        Avatar[] avatars = {avatar1, avatar2};

        for (int i = 0; i < size; i++) {
            avatar1.randomLinear(panelWidth, panelHeight, obstacles, avatars);

            //Verify it stays inside panel bounds
            assertTrue(avatar1.getX() >= 0 && avatar1.getX() <= panelWidth - size);
            assertTrue(avatar1.getY() >= 0 && avatar1.getY() <= panelHeight - size);

            //Verify it doesn't go inside an obstacle
            Rectangle future = new Rectangle(avatar1.getX(), avatar1.getY(), size, size);
            for (Obstacle o : obstacles) {
                assertFalse(future.intersects(o.getBounds()));
            }

            //Verify it doesn't collides with avatars
            assertFalse(Math.abs(avatar1.getX() - avatar2.getX()) < size && Math.abs(avatar1.getY() - avatar2.getY()) < size);
        }
    }
}
