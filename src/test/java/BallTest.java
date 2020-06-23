import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.ball.Ball;
import model.ball.BallImpl;
import model.balllaucher.BallLauncher;
import model.balllaucher.BallLauncherImpl;
import model.obstacle.Obstacle;
import model.obstacle.RectangularObstacle;
import model.world.GameWorld;
import model.world.GameWorldImpl;

class BallTest {

    @Test
    void moveBall() {
        Ball ball = new BallImpl();
        Pair<Double, Double> newPosition =  Pair.of(10., 10.);
        ball.move(newPosition);
        assertEquals(newPosition, ball.getPosition());
    }

    @Test
    void createCustomBall() {
        Ball b = new BallImpl(100);
        assertEquals(100, b.getRadius());
    }

    @Test
    void ballStuck() {
        GameWorld world = new GameWorldImpl();
        Obstacle obstacle = new RectangularObstacle(Pair.of(0., 10.), 0);
        world.addObstacles(List.of(obstacle));
        world.setNewTurn();
        world.getBallLauncher().launch();
        while (!world.getBall().isStuck()) {
            world.update(1, Pair.of(0., 10.));
        }
        assertTrue(world.getBall().isStuck());
    }

    @Test
    void ballOut() {
        GameWorld world = new GameWorldImpl();
        world.setNewTurn();
        world.getBallLauncher().launch();
        while (!world.getBall().isOut()) {
            world.update(1, Pair.of(0., 10.));
        }
        assertTrue(world.getBall().isOut());
    }

}
