import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * The Avatar class represents an avatar in the game environment.
 * <p>
 * It handles avatar construction, avatar movements and collision detection, as well as avatar rendering.
 *
 * @author Kateri Duranceau
 * @version 1.0
 * @since 2025-11-05
 */
class Avatar {
    private int x;
    private int y;
    private final int size;
    private final Color color;
    private final Random rand;
    private final String motionType;

    /**
     * Constructs an avatar object with an initial position, a size, a random color and a random motion type.
     *
     * @param x          The x coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param y          The y coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param size       The size of an avatar.
     * @param motionType The random motion type the avatar will use to move.
     * @throws IllegalArgumentException If the avatar has been given a negative size and position coordinates, when its position coordinates are out of bounds of the game panel and when it has been assigned an invalid motion type.
     */
    public Avatar(int x, int y, int size, String motionType, int panelWidth, int panelHeight) {
        if (x < 0 || y < 0 || size < 0)
            throw new IllegalArgumentException("Avatar size and position must be non-negative.");

        if (x > panelWidth || y > panelHeight)
            throw new IllegalArgumentException("The avatar is out of bounds of the game panel.");

        if (!motionType.equals("randomlinear") && !motionType.equals("randommotion"))
            throw new IllegalArgumentException("Invalid motion type.");

        if (size > panelWidth || size > panelHeight)
            throw new IllegalArgumentException("Avatar size too big for the game panel.");

        this.x = x;
        this.y = y;
        this.size = size;
        this.rand = new Random();
        this.color = new Color(randColor(), randColor(), randColor());
        this.motionType = motionType;
    }

    /**
     * This method is used to get a randomly generated number that will be converted to a color.
     *
     * @return int The randomly generated number.
     */
    private int randColor() {
        return 100 + rand.nextInt(156);
    }

    /**
     * This method is used to get the x coordinate of an avatar.
     *
     * @return int The x coordinate of the avatar.
     */
    public int getX() {
        return this.x;
    }

    /**
     * This method is used to get the y coordinate of an avatar.
     *
     * @return int The y coordinate of the avatar.
     */
    public int getY() {
        return this.y;
    }

    /**
     * This method is used to verify that the avatar is in bounds of the game panel dimensions.
     *
     * @param x           The x coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param y           The y coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param panelWidth  The width of the game panel.
     * @param panelHeight The height of the game panel.
     * @return boolean The boolean indicating true if the avatar's position is within bounds, and false if it exceeds the dimension of the game panel.
     */
    public boolean isInBounds(int x, int y, int panelWidth, int panelHeight) {
        return x <= panelWidth - size && x >= 0 && y >= 0 && y <= panelHeight - size;
    }

    /**
     * This method is used to determine if an avatar collides with an obstacle on the game panel.
     *
     * @param x         The x coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param y         The y coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param obstacles The list of obstacles on the game panel.
     * @return boolean The boolean indicating true if the avatar collides with an obstacle, or false if it doesn't.
     */
    public boolean isInObstacle(int x, int y, java.util.List<Obstacle> obstacles) {
        Rectangle futureBounds = new Rectangle(x, y, size, size);

        if (obstacles == null) return false;

        if (obstacles.isEmpty()) return false;

        for (Obstacle obs : obstacles) {
            if (obs.getBounds().intersects(futureBounds)) return true;
        }
        return false;
    }

    /**
     * This method is used to determine if an avatar collides with another one on the game panel.
     *
     * @param x       The x coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param y       The y coordinate of the top left corner of the rectangle surrounding the round avatar.
     * @param avatars The list of avatars on the game panel.
     * @return true if the avatar collides with another one, or false if it doesn't.
     */
    public boolean collides(int x, int y, Avatar[] avatars) {
        for (Avatar avatar : avatars) {
            if (avatar == null || avatar == this) continue;
            if ( Math.abs(avatar.getX() - x) < size && Math.abs(avatar.getY() - y) < size) return true; // both must overlap to be blocked
        }
        return false;
    }

    /**
     * This method is used to call the appropriate motion function to move the avatar, given their motion type attribute.
     *
     * @param panelWidth  The width of the game panel.
     * @param panelHeight The height of the game panel.
     * @param obstacles   The list of obstacles on the game panel.
     * @param avatars     The list of avatars on the game panel.
     * @throws IllegalArgumentException if the Game Panel dimensions are too small for all the avatars to be placed and move.
     */
    public void move(int panelWidth, int panelHeight, List<Obstacle> obstacles, Avatar[] avatars) {

        if (panelWidth < size * avatars.length || panelHeight < size * avatars.length)
            throw new IllegalArgumentException("Invalid GamePanel dimensions, too small for the avatars to move.");

        if (motionType.equals("randommotion")) randomMotion(panelWidth, panelHeight, obstacles, avatars);

        else randomLinear(panelWidth, panelHeight, obstacles, avatars);
    }

    /**
     * This method is used to move the avatar (update it's x and y coordinates) in a random linear motion.
     * <p>
     * It picks a random direction, makes the avatar go in a straight line in that
     * direction until it gets blocks by the pannel bounds, an obstacle or an other
     * avatar, then changes directions. This process is done 4 times per method call.
     * <p>
     * <b>Note:</b> The linear motion is applied in a way that enforces the avatar to stay in bounds of the game panel.
     *
     * @param panelWidth  The width of the game panel.
     * @param panelHeight The height of the game panel.
     * @param obstacles   The list of obstacles in the game.
     * @param avatars     The list of avatars on the game panel.
     */
    public void randomLinear(int panelWidth, int panelHeight, java.util.List<Obstacle> obstacles, Avatar[] avatars) {
        for (int i = 0; i < 4; i++) {
            int direction = rand.nextInt(4);
            int dx = 0;
            int dy = 0;

            switch (direction) {
                case 0 -> dx = 1;
                case 1 -> dx = -1;
                case 2 -> dy = 1;
                case 3 -> dy = -1;
                default -> throw new RuntimeException("Invalid direction generated.");
            }

            int newX = x + dx;
            int newY = y + dy;

            while (true) {
                if (isInObstacle(newX, newY, obstacles)) break;
                if (!isInBounds(newX, newY, panelWidth, panelHeight)) break;
                if (collides(newX, newY, avatars)) break;

                x = newX;
                y = newY;
                newX += dx;
                newY += dy;
            }
        }
    }

    /**
     * This method moves the avatar (update it's x and y position) in a random motion.
     * <p>
     * <b>Note:</b> The random motion is applied in a way that enforces the avatar to stay in bounds of the game panel.
     *
     * @param panelWidth  The width of the game panel.
     * @param panelHeight The height of the game panel.
     * @param obstacles   The list of obstacles on the game panel.
     * @param avatars     The list of avatars on the game panel.
     */
    public void randomMotion(int panelWidth, int panelHeight, java.util.List<Obstacle> obstacles, Avatar[] avatars) {
        int dx = rand.nextInt(10) - 5;
        int dy = rand.nextInt(10) - 5;

        int newX = Math.max(0, Math.min(x + dx, panelWidth - size));
        int newY = Math.max(0, Math.min(y + dy, panelHeight - size));

        if (isInObstacle(newX, newY, obstacles)) return;
        if (collides(newX, newY, avatars)) return;

        x = newX;
        y = newY;
    }

    /**
     * This method is used to draw an avatar on the game panel.
     *
     * @param g the {@link Graphics} object used to draw on the game panel.
     */
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }
}