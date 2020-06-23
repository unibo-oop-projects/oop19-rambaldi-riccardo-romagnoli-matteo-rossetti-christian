import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.obstacle.CircularObstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.RectangularObstacle;
import model.world.GameWorld;
import model.world.GameWorldImpl;

public class ObstacleTest {

    private final double X = 0;
    private final double Y = 2;
    private final Double angle = 0.7853981633974;
    private RectangularObstacle rectangle;
    private CircularObstacle circle;
    private GameWorld world;

    //Base test of RectangularObstacle
    @Test
    void testRectangularObstacleCreation() {

        //Create a rectangular obstacle
        rectangle = new RectangularObstacle(Pair.of(X, Y), angle);

        //Test default parameter
        assertEquals(rectangle.getBehaviour(), ObstacleBehaviour.BLU);
        assertEquals(rectangle.getMeasures(), List.of(2., 1.));
        assertEquals(rectangle.getPosition(), Pair.of(X, Y));
        assertTrue(rectangle.getAngle().equals(this.angle));
        assertFalse(rectangle.hit());

        //Set new behaviour
        rectangle.setObstacleBehaviour(ObstacleBehaviour.PURPLE);
        assertNotNull(rectangle.getBehaviour());
        assertEquals(rectangle.getBehaviour(), ObstacleBehaviour.PURPLE);
        rectangle.setObstacleBehaviour(ObstacleBehaviour.GREEN);
        assertNotNull(rectangle.getBehaviour());
        assertEquals(rectangle.getBehaviour(), ObstacleBehaviour.GREEN);
    }

    //Base test of CircularObstacle
    @Test
    void testCircularObstacleCreation() {

        //Create a circular obstacle
        circle = new CircularObstacle(Pair.of(X, Y));

        //Test default parameter
        assertEquals(circle.getBehaviour(), ObstacleBehaviour.BLU);
        assertEquals(circle.getMeasures(), List.of(2.));
        assertEquals(circle.getPosition(), Pair.of(X, Y));
        assertFalse(circle.hit());

        //Set new behaviour
        circle.setObstacleBehaviour(ObstacleBehaviour.PURPLE);
        assertNotNull(circle.getBehaviour());
        assertEquals(circle.getBehaviour(), ObstacleBehaviour.PURPLE);
        circle.setObstacleBehaviour(ObstacleBehaviour.GREEN);
        assertNotNull(circle.getBehaviour());
        assertEquals(circle.getBehaviour(), ObstacleBehaviour.GREEN);
    }

    @Test
    void testCollisionDetection() {

        //Create a rectangular obstacle and add to the world
        world = new GameWorldImpl();
        rectangle = new RectangularObstacle(Pair.of(X, Y), angle);
        world.addObstacles(List.of(rectangle));

        //Initialize the world 
        world.setNewTurn();
        world.getBallLauncher().launch();
        world.update(10, Pair.of(0.,1.));

        //Check if the ball hit the obstacle
        assertTrue(rectangle.hit());
    }

}
