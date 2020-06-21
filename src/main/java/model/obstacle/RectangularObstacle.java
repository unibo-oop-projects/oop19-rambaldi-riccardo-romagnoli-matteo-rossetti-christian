 package model.obstacle;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Vector2;

/**
 * This class models the object obstacle rectangle from the physical's point of view.
 */

public class RectangularObstacle extends AbstractObstacle {

    private static final double GRAVITY = 50;

    private double height = 1;
    private double width = 2;
    private Pair<Double, Double> position;
    private Body physicalBody;
    private double angle;
    private ObstacleBehaviour color;
    private boolean hit;

    public RectangularObstacle(final Pair<Double, Double> position, final double angle) {
        this.position = Pair.of(position.getLeft(), position.getRight());
        this.angle = angle;
        this.color = ObstacleBehaviour.BLU;
        this.physicalBody = new Body();

        BodyFixture fix = new BodyFixture(new Rectangle(width, height));
        this.physicalBody.addFixture(fix);
        this.physicalBody.rotate(this.angle);
        this.physicalBody.translate(new Vector2(this.position.getLeft(), this.position.getRight()));
        this.physicalBody.setMass(MassType.INFINITE);
        this.physicalBody.setGravityScale(GRAVITY);
        this.physicalBody.getFixture(0).setSensor(true);

    }

    /**
     * @return the behaviour of this obstacle based on its color. The behaviour is an enumeration. 
     */
    @Override
    public ObstacleBehaviour getBehaviour() {
        // TODO Auto-generated method stub
        return this.color;
    }

    /**
     * @return a pair of the position's obstacle in the world's coordinate.
     */
    @Override
    public Pair<Double, Double> getPosition() {
        // TODO Auto-generated method stub
        return this.position;
    }

    /**
     * Set the field hit to true, if the obstacle was hit. This field is set false by default.
     * @return this hit field.
     */
    @Override
    public boolean hit() {
        // TODO Auto-generated method stub
        this.hit = !this.physicalBody.getContacts(false).isEmpty();
        return this.hit;
    }

    /**
     * @return the width of this obstacle.
     */
    public Double getWidth() {
        // TODO Auto-generated method stub
        return this.width;
    }

    /**
     * @return the height if this obstacle.
     */
    public Double getHeight() {
        // TODO Auto-generated method stub
        return this.height;
    }

    /**
     * @return this obstacle's type of shape. ObstacleType is an enumeration.
     */
    @Override
    public ObstacleType getType() {
        // TODO Auto-generated method stub
        return ObstacleType.RECTANGLE;
    }

    /**
     * @return this obstacle's body.
     */
    @Override
    public Body getPhysicalBody() {
        // TODO Auto-generated method stub
        return this.physicalBody;
    }

    /**
     * @return this obstacle's angle, in radiant.
     */
    public final double getAngle() {
        return this.angle;
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub
        if (this.hit()) {
            this.physicalBody.setActive(false);
        }
    }

    @Override
    public void setObstacleBehaviour() {
        // TODO Auto-generated method stub
        this.color = ObstacleBehaviour.BLU;
    }

}
