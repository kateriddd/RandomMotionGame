import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * This class launches the Random Motion Game with Obstacles.
 * It creates the main game window and adds the {@link GamePanel} where avatars move around obstacles.
 * This is the entry point for the game.
 *
 * @author Kateri Duranceau
 * @version 1.0
 * @since 2025-11-05
 */
public class RandomMotionGameWithObstacles extends JFrame {
    /**
     * This method is used to set the elements in the JFrame, such as the title, the game window size and its visibility,
     * as well as creating the game panel.
     */
    public RandomMotionGameWithObstacles() {
        setTitle("Random Motion Game with Obstacles");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new GamePanel());
        setVisible(true);
    }

    /**
     * This method is used to start the Random Game With Obstacles by creating a {@link RandomMotionGameWithObstacles} object.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(RandomMotionGameWithObstacles::new);
    }
}