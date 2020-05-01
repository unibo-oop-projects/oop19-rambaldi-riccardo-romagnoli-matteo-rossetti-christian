package model;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;

/**
 * 
 *
 */
public interface Ball {

    /**
     * Method to update the status of the ball.
     */
    void update();

    /**
     * 
     * @return the position of the Ball
     */
    Pair<Double, Double> getPosition();

    /**
     * 
     * @return the radius of the Ball
     */
    List<Double> getMeasure();

    /**
     * 
     * @return true is the Ball is outside the game field, false otherwise
     */
    boolean isOut();

    /**
     * 
     * @return true if the Ball is ready to be launched by the Launcher, false otherwise
     */
    boolean isReadyToLaunch();

    /**
     * 
     * @return true if the ball is stuck and the game cannot continue
     */
    boolean isStuck();
}
