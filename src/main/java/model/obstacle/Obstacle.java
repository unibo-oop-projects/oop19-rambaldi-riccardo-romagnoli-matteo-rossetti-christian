package model.obstacle;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;

/**
 * 
 *
 */

public interface Obstacle {

    /**
     * @return the {@link ObstacleBehaviour} of this {@link Obstacle} based on its color. The {@link ObstacleBehaviour} is an enumeration.
     */
    ObstacleBehaviour getBehaviour();

    /**
     * @return the shape of the {@link Obstacle}
     */
    ObstacleType getType();

    /**
     * @return a {@link Pair} of the position's {@link Obstacle}.
     */
    Pair<Double, Double> getPosition();

    /**
     * Check if the {@link Obstacle} was hit.
     */
    void update();

    /**
     * Set the field hit to true if the {@link Obstacle} was hit. This field is set false by default.
     * @return this hit field.
     */
    boolean hit();

    /**
     * @return the measure of the {@link Obstacle} (radius or width and height).
     */
    List<Double> getMeasures();

    /**
     * @return the {@link Obstacle}'s body.
     */
    Body getPhysicalBody();

    /**
     * Set the behaviour of the {@link Obstacle}.
     * @param color of the {@link Obstacle}.
     */
    void setObstacleBehaviour(ObstacleBehaviour color);
}
