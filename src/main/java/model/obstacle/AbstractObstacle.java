package model.obstacle;

import java.util.List;

import org.dyn4j.dynamics.Body;

public abstract class AbstractObstacle implements Obstacle {

    abstract ObstacleType getType();

    protected abstract Body getPhysicalBody();
}
