package model.ball;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.geometry.Vector2;

/**
 * Interface to model the ball.
 */
public interface Ball {

    /**
     * Method to update the status of the {@link Ball}.
     */
    void update();

    /**
     * Method to move the {@link Ball} in a specific position of the game field.
     * @param position of the Ball
     */
    void move(Pair<Double, Double> position);

    /**
     * 
     * @return the position of the {@link Ball}
     */
    Pair<Double, Double> getPosition();

    /**
     * 
     * @return the radius of the {@link Ball}
     */
    Double getRadius();

    /**
     * 
     * @return the {@link Body} of the {@link Ball}
     */
    Body getPhysicalBody();

    /**
     * Method to set if the {@link Ball} is loaded in the {@link BallLauncher}.
     * @param r
     */
    void setReadyToLaunch(boolean r);

    /**
     * 
     * @return true if the {@link Ball} is ready to be launched by the {@link BallLauncher}, false otherwise
     */
    boolean isReadyToLaunch();

    /**
     * Method to launch the {@link Ball}.
     * @param impulse the force to apply to the Ball 
     */
    void launch(Vector2 impulse);

    /**
     * 
     * @return true is the {@link Ball} is outside the game field, false otherwise
     */
    boolean isOut();

    /**
     * 
     * @return true if the {@link Ball} is stuck and the game cannot continue
     */
    boolean isStuck();
}
