import junit.framework.*;


public class RandomMOtionGameWithObstaclesTest extends TestCase {

    public void testRandomMotionGameWithObstacles() {
        RandomMotionGameWithObstacles frame = null;
        try {
            frame = new RandomMotionGameWithObstacles();

            // Check basic frame setup
            assertEquals("Random Motion Game with Obstacles", frame.getTitle());
            assertEquals(800, frame.getWidth());
            assertEquals(600, frame.getHeight());
            assertEquals(javax.swing.JFrame.EXIT_ON_CLOSE, frame.getDefaultCloseOperation());

            // Check that the frame contains a GamePanel
            assertEquals(1, frame.getContentPane().getComponentCount());
            assertTrue(frame.getContentPane().getComponent(0) instanceof GamePanel);

        } catch (Exception e) {
            fail("Constructor threw exception: " + e.getMessage());
        } finally {
            if (frame != null) {
                frame.dispose();  // Clean up window
            }
        }
    }

    public void testMain(){
        try {
            RandomMotionGameWithObstacles.main(new String[]{});
        } catch (Exception e) {
            fail("main() threw exception: " + e.getMessage());
        }
    }
}
