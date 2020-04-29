package model;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;

public interface Obstacle {

    ObstacleBehaviour getBehaviour();

    Pair<Double, Double> getPosition();

    void update(Body ball);

    boolean hit();

}
