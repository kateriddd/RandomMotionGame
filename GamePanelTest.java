import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import junit.framework.*;


public class GamePanelTest extends TestCase {
    public void testGamePanel() {
        GamePanel panel = new GamePanel();
        panel.setSize(800, 600);

        // Access private avatars array field with reflexion for testing purposes
        Avatar[] avatars;
        try {
            var avatarsField = GamePanel.class.getDeclaredField("avatars");
            avatarsField.setAccessible(true);
            avatars = (Avatar[]) avatarsField.get(panel);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Access private obstacles list  field with reflexion for testing purposes
        ArrayList<Obstacle> obstacles;
        try {
            var obstaclesField = GamePanel.class.getDeclaredField("obstacles");
            obstaclesField.setAccessible(true);
            obstacles = (ArrayList<Obstacle>) obstaclesField.get(panel);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // TEST: CORRECT NUMBER OF AVATARS CREATED
        if (avatars.length != 10) throw new AssertionError("Expected 10 avatars, found " + avatars.length);

        // TEST 2: AVATARS ARE CREATED WITHIN BOUNDS OF GAME PANNEL
        for (Avatar a : avatars) {
            if (a.getX() < 0 || a.getX() > panel.getWidth() - 20)
                throw new AssertionError("Avatar X out of bounds: " + a.getX());
            if (a.getY() < 0 || a.getY() > panel.getHeight() - 20)
                throw new AssertionError("Avatar Y out of bounds: " + a.getY());
        }

        // TEST 3: AVATARS DON'T SPAWN INTO AN OBSTACLE
        for (Avatar a : avatars) {
            Rectangle avatarRect = new Rectangle(a.getX(), a.getY(), 20, 20);
            for (Obstacle obs : obstacles) {
                if (obs.getBounds().intersects(avatarRect))
                    throw new AssertionError("Avatar spawned inside obstacle.");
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

    public void testActionPerformed() {
        GamePanel panel = new GamePanel();
        panel.setSize(800, 600);

        // Access private avatars array field with reflexion for testing purposes
        Avatar[] avatarsBefore;
        try {
            var avatarsField = GamePanel.class.getDeclaredField("avatars");
            avatarsField.setAccessible(true);
            avatarsBefore = (Avatar[]) avatarsField.get(panel);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //Deep copy the values
        int[][] beforePositions = new int[avatarsBefore.length][2];
        for (int i = 0; i < avatarsBefore.length; i++) {
            beforePositions[i][0] = avatarsBefore[i].getX();
            beforePositions[i][1] = avatarsBefore[i].getY();
        }

        // Sample action
        ActionEvent e = new ActionEvent(panel, ActionEvent.ACTION_PERFORMED, null);

        try {
            panel.actionPerformed(e); // Call the method under test
        } catch (Exception ex) {
            fail("actionPerformed threw an exception: " + ex.getMessage());
        }

        // Capture avatar positions after
        Avatar[] avatarsAfter;
        try {
            var avatarsField = GamePanel.class.getDeclaredField("avatars");
            avatarsField.setAccessible(true);
            avatarsAfter = (Avatar[]) avatarsField.get(panel);
        } catch (Exception exe) {
            throw new RuntimeException(exe);
        }

        boolean moved = false;
        for (int i = 0; i < avatarsAfter.length; i++) {
            int beforeX = beforePositions[i][0];
            int beforeY = beforePositions[i][1];
            int afterX = avatarsAfter[i].getX();
            int afterY = avatarsAfter[i].getY();

            // Check bounds
            assertTrue(afterX >= 0 && afterX <= panel.getWidth() - 20);
            assertTrue(afterY >= 0 && afterY <= panel.getHeight() - 20);

            // Check movement
            if (beforeX != afterX || beforeY != afterY) {
                moved = true;
            }
        }
        //Verify at least one moved (i.e. the actionEvent triggered a movement/action)
        assertTrue(moved);
    }
}
