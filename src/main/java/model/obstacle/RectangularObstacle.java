 package model.obstacle;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Vector2;

/**
 * The RectangularObstacle class creates a rectangular obstacle from the physical point of view extending the {@link AbstractObstacle} interface.
 */

public class RectangularObstacle extends AbstractObstacle {

    private double height = 1;
    private double width = 2;
    private double angle;

    /**
     * @param position of the {@link Obstacle}'s center. 
     * @param angle (in radians).
     */

    public RectangularObstacle(final Pair<Double, Double> position, final double angle) {
        super.position = Pair.of(position.getLeft(), position.getRight());
        this.angle = angle;
        super.color = ObstacleBehaviour.BLU;
        super.physicalBody = new Body();
        super.measures.addAll(List.of(this.width, this.height));

        BodyFixture fix = new BodyFixture(new Rectangle(this.width, this.height));
        super.physicalBody.addFixture(fix);
        super.physicalBody.rotate(this.angle);
        super.physicalBody.translate(new Vector2(super.position.getLeft(), super.position.getRight()));
        super.physicalBody.setMass(MassType.INFINITE);
    }

    @Override
    public final ObstacleType getType() {
        return ObstacleType.RECTANGLE;
    }

    /**
     * @return the {@link Obstacle}'s angle (in radians).
     */
    public final double getAngle() {
        return this.angle;
    }
}
