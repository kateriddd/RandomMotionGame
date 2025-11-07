import java.awt.*;


/**
 * The Obstacle class represents a rectangular obstacle in the game environment.
 * <p>
 * An obstacle has a fixed position and size on the game panel, and is used to block avatar movements.
 *
 * @author Kateri Duranceau
 * @version 1.0
 * @since 2025-11-05
 */
class Obstacle {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color = Color.GRAY;

    /**
     * Constructs a new {@code Obstacle} for the random motion game.
     *
     * @param x           The x coordinate of the top left corner of the obstacle rectangle.
     * @param y           The y coordinate of the top left corner of the obstacle rectangle.
     * @param width       The width of the top left corner of the obstacle rectangle.
     * @param height      The height of the top left corner of the obstacle rectangle.
     * @param panelHeight The height of the game panel.
     * @param panelWidth  The width of the game panel.
     * @throws IllegalArgumentException When the width or height are bigger than the game panel dimensions, when x or y are negative, or when the height or width are less than 0.
     */
    public Obstacle(int x, int y, int width, int height, int panelHeight, int panelWidth) {
        if (x < 0 || y < 0) throw new IllegalArgumentException("Obstacle x and y must be non-negative.");

        if (x > panelWidth - width || y > panelHeight - height)
            throw new IllegalArgumentException("Obstacle dimensions out of bounds of the game panel.");

        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Obstacle width and height should be > 0.");

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * This method is used to get the x, y, width and height information of an obstacle.
     *
     * @return Rectangle The rectangle object representing the obstacle.
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * This method is used to draw an obstacle on the game panel of the set color in the obstacle object.
     *
     * @param g the {@link Graphics} object used to draw on the game panel.
     */
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}