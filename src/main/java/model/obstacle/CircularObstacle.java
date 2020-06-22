package model.obstacle;

import org.apache.commons.lang3.tuple.Pair;

import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;

/*
 * The CircularObstacle class creates a circular obstacle from the physical point of view extending the {@link AbstractObstacle} class.
 */

public class CircularObstacle extends AbstractObstacle {

    private Double radius = 2.;

    public CircularObstacle(final Pair<Double, Double> position) {
        super.position = Pair.of(position.getLeft(), position.getRight());
        super.physicalBody = new Body();
        super.color = ObstacleBehaviour.BLU;
        super.measures.add(radius);

        BodyFixture fix = new BodyFixture(new Circle(this.radius));
        this.physicalBody.addFixture(fix);
        this.physicalBody.setMass(MassType.INFINITE);
        this.physicalBody.translate(new Vector2(this.position.getLeft(), this.position.getRight()));
    }

    @Override
    public final ObstacleType getType() {
        return ObstacleType.CIRCLE;
    }
}
