import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.ball.Ball;
import model.ball.BallImpl;
import model.obstacle.CircularObstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.RectangularObstacle;
import model.world.GameWorld;
import model.world.GameWorldImpl;

public class ObstacleTest {

    private final double X = 0;
    private final double Y = 4;
    private final Double angle = 0.7853981633974;

    //Base test of RectangularObstacle
    @Test
    void testRectangularObstacleCreation() {

        //Create a rectangular obstacle
        RectangularObstacle rectangle = new RectangularObstacle(Pair.of(X, Y), angle);

        //Check default parameter
        assertEquals(rectangle.getBehaviour(), ObstacleBehaviour.BLU);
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
        CircularObstacle circle = new CircularObstacle(Pair.of(X, Y));

        //Test default parameter
        assertEquals(circle.getBehaviour(), ObstacleBehaviour.BLU);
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
    void testCircularObstacleCollisionDetection() {

        //Create a circular obstacle and the world
        GameWorld world = new GameWorldImpl();
        CircularObstacle circle = new CircularObstacle(Pair.of(X, Y));

        //Initialize the world and add the ball
        world.addObstacles(List.of(circle));
        world.setNewTurn();
        world.getBallLauncher().launch();

        //Check if the ball hit the obstacle
        while (!circle.hit()) {
            world.update(1, Pair.of(0., 1.));
        }
        assertTrue(circle.hit());
    }

    @Test
    void testRectangularObstacleCollisionDetection() {

        //Create a circular obstacle and the world
        GameWorld world = new GameWorldImpl();
        RectangularObstacle rectangle = new RectangularObstacle(Pair.of(X, Y), angle);

        //Initialize the world and add the ball
        world.addObstacles(List.of(rectangle));
        world.setNewTurn();
        world.getBallLauncher().launch();

        //Check if the ball hit the obstacle
        while (!rectangle.hit()) {
            world.update(1, Pair.of(0., 1.));
        }
        assertTrue(rectangle.hit());
    }

}
