package model.character;

import org.apache.commons.lang3.tuple.Pair;

import model.ball.Ball;
import model.ball.BallImpl;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.ObstacleType;
import model.world.GameWorld;

/**
 * This is the implementation of {@link Character} interface.
 *
 */
public class BigBall implements Character {

    private final String name;
    private double newPosX;
    private double newPosY;

    public BigBall() {
        this.name = "Big Ball";
    }

    @Override
    public final void usePower(final GameWorld world) {

        Obstacle greenObstacle = world.getHitObstacles().stream().filter(o -> o.getBehaviour() == ObstacleBehaviour.GREEN)
                .findFirst().get();
        final Ball oldball = world.getBall();
        final Ball newball = new BallImpl(oldball.getRadius() * 2);
        newball.getPhysicalBody().setLinearVelocity(oldball.getPhysicalBody().getLinearVelocity());
        newball.move(oldball.getPosition());

        if (greenObstacle.getType() == ObstacleType.RECTANGLE) {
            newPosX = oldball.getPosition().getLeft()
                    + oldball.getRadius() * Math.sin(Math.PI - greenObstacle.getMeasures().get(2));
            newPosY = oldball.getPosition().getRight()
                    + oldball.getRadius() * Math.sin(Math.PI - greenObstacle.getMeasures().get(2));
        }
        
        
        

        newball.move(Pair.of(newPosX, newPosY));
        world.setBall(newball);

    }

    @Override
    public final String getName() {
        return this.name;
    }

    @Override
    public void deletePower(GameWorld gameWorld) {
        // TODO Auto-generated method stub
        
    }

}
