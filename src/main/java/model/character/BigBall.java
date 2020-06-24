package model.character;

import model.ball.Ball;
import model.ball.BallImpl;
import model.world.GameWorld;

/**
 * This is the implementation of {@link Character} interface.
 *
 */
public class BigBall implements Character {

    private final String name;

    public BigBall() {
        this.name = "Big Ball";
    }

    @Override
    public final void usePower(final GameWorld world) {

        final Ball oldball = world.getBall();
        final Ball newball = new BallImpl(oldball.getRadius() * 2);
        newball.getPhysicalBody().setLinearVelocity(oldball.getPhysicalBody().getLinearVelocity());
        newball.move(oldball.getPosition());
        world.setBall(newball);

    }

    @Override
    public final String getName() {
        return this.name;
    }

}
