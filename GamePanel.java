import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


/**
 * The GamePanel class handles rendering, avatar movement and initial placement, and obstacle placement.
 * <p>
 * It is added to the JFrame by {@link RandomMotionGameWithObstacles}.
 *
 * @author Kateri Duranceau
 * @version 1.0
 * @since 2025-11-05
 */
class GamePanel extends JPanel implements ActionListener {
    private final int NUM_AVATARS = 10;
    private final int AVATAR_SIZE = 20;
    private final Avatar[] avatars;
    private final java.util.List<Obstacle> obstacles;
    private final javax.swing.Timer timer;

    /**
     * Constructs a new {@link GamePanel} for the random motion game.
     * <p>
     * It creates a predefined set of obstacles and initializes a fixed number of avatars with random positions and motion types within the panel bounds.
     * It assures that avatars don't spawn inside an obstacle. It also starts the game timer for animation updates.
     * <p>
     * <b>The timer is set to trigger an actionEvent at every 100 millisecond in our case.</b>
     */
    public GamePanel() {
        setBackground(Color.BLACK);
        avatars = new Avatar[NUM_AVATARS];
        obstacles = new ArrayList<>();
        Random rand = new Random();

        obstacles.add(new Obstacle(200, 150, 100, 200, 600, 800));
        obstacles.add(new Obstacle(500, 300, 150, 100, 600, 800));
        obstacles.add(new Obstacle(350, 50, 80, 80, 600, 800));

        for (int i = 0; i < NUM_AVATARS; i++) {
            int x;
            int y;
            String motionType = rand.nextBoolean() ? "randomlinear" : "randommotion";

            do {
                x = rand.nextInt(800 - AVATAR_SIZE);
                y = rand.nextInt(600 - AVATAR_SIZE);
            } while (isInObstacle(x, y, obstacles));

            avatars[i] = new Avatar(x, y, AVATAR_SIZE, motionType, 800, 600);
        }
        timer = new javax.swing.Timer(100, this);
        timer.start();
    }

    /**
     * This method is used to determine if an avatar collides with an obstacle on the game panel.
     *
     * @param x         The x coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param y         The y coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param obstacles The list of obstacles on the game panel.
     * @return The boolean indicating true if the avatar collides with an obstacle, or false if it doesn't.
     */
    private boolean isInObstacle(int x, int y, java.util.List<Obstacle> obstacles) {
        Rectangle avatarBounds = new Rectangle(x, y, AVATAR_SIZE, AVATAR_SIZE);
        for (Obstacle obs : obstacles) {
            if (obs.getBounds().intersects(avatarBounds)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method draws all the game elements, the avatars and the obstacles on the GamePanel.
     * <p>
     * It overrides {@link JPanel#paintComponent(Graphics)} to render the current game state.
     * It first calls {@code super.paintComponent(g)} to clear the panel, then draws each obstacle and avatar.
     *
     * @param g the {@link Graphics} object used to draw on the game panel.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Obstacle obs : obstacles) {
            obs.draw(g);
        }
        for (Avatar avatar : avatars) {
            avatar.draw(g);
        }
    }

    /**
     * This method is triggered by the timer to update the game state by making each avatar perform an action.
     * <p>
     * It repaints the game panel to reflect the updated state at the end.
     *
     * @param e The event triggered by the timer every 100ms.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        for (Avatar avatar : avatars) {
            try {
                avatar.move(getWidth(), getHeight(), obstacles, avatars);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
        repaint();
    }
}