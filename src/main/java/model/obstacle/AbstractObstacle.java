package model.obstacle;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;

/**
 * The AbstractObstacle class implements the {@link Obstacle} class. 
 */

public abstract class AbstractObstacle implements Obstacle {

    protected Body physicalBody;
    protected boolean hit;
    protected Pair<Double, Double> position;
    protected ObstacleBehaviour color;
    protected List<Double> measures;

    public final ObstacleBehaviour getBehaviour() {
        return this.color;
    }

    public final Pair<Double, Double> getPosition() {
        return this.position;
    }

    public final Body getPhysicalBody() {
        return this.physicalBody;
    }

    public final boolean hit() {
        this.hit = !this.physicalBody.getContacts(false).isEmpty();
        return this.hit;
    }

    public final void update() {
        if (this.hit()) {
            this.physicalBody.setActive(false);
        }
    }

    public final List<Double> getMeasures() {
        return this.measures;
    }

    public final void setObstacleBehaviour(final ObstacleBehaviour color) {
        this.color = color;
    }
}
