 package model.obstacle;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Rectangle;

import model.world.WorldSettings;

/**
 * The RectangularObstacle class creates a rectangular obstacle from the physical point of view extending the {@link AbstractObstacle} interface.
 */

public class RectangularObstacle extends AbstractObstacle {

    private double height = WorldSettings.WORLD_HEIGHT * 0.1;
    private double width = WorldSettings.WORLD_HEIGHT * 0.03;
    private Double angle;

    /**
     * @param position of the {@link Obstacle}'s center. 
     * @param angle (in radians).
     */
    public RectangularObstacle(final Pair<Double, Double> position, final double angle) {
        BodyFixture fix = new BodyFixture(new Rectangle(this.width, this.height));
        this.angle = angle;
        super.setBody(fix, position);
        super.measures.addAll(List.of(this.width, this.height, this.angle));
        super.physicalBody.rotate(Math.toRadians(this.angle));
    }

    @Override
    public final ObstacleType getType() {
        return ObstacleType.RECTANGLE;
    }

    /**
     * @return the {@link Obstacle}'s angle (in grades).
     */
    public final Double getAngle() {
        return this.angle;
    }
}
