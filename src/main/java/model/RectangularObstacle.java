package model;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Vector2;

public class RectangularObstacle extends AbstractObstacle {

    private static final double GRAVITY = 50;

    private double height;
    private double width;
    private Pair<Double, Double> position;
    private Body physicalBody;
    private double angle;
    private ObstacleBehaviour color;
    private boolean hit;

    public RectangularObstacle(final List<Double> measure, final Pair<Double, Double> position, final double angle, final ObstacleBehaviour color) {
        this.position = Pair.of(position.getLeft(), position.getRight());
        this.angle = angle;
        this.color = color;
        this.height = measure.get(0);
        this.width = measure.get(1);
        this.physicalBody = new Body();

        BodyFixture fix = new BodyFixture(new Rectangle(width, height));
        this.physicalBody.addFixture(fix);
        this.physicalBody.rotate(this.angle);
        this.physicalBody.translate(new Vector2(this.position.getLeft(), this.position.getRight()));
        this.physicalBody.setMass(MassType.INFINITE);
        this.physicalBody.setGravityScale(GRAVITY);

    }

    @Override
    public ObstacleBehaviour getBehaviour() {
        // TODO Auto-generated method stub
        return this.color;
    }

    @Override
    public Pair<Double, Double> getPosition() {
        // TODO Auto-generated method stub
        return this.position;
    }

    @Override
    public void update(final Body ball) {
        // TODO Auto-generated method stub
        this.hit = this.physicalBody.isInContact(ball);
    }

    @Override
    public boolean hit() {
        // TODO Auto-generated method stub
        return this.hit;
    }

    @Override
    public List<Double> getMeasure() {
        // TODO Auto-generated method stub
        return List.of(width, height);
    }

    @Override
    public ObstacleType getType() {
        // TODO Auto-generated method stub
        return ObstacleType.RECTANGLE;
    }

    @Override
    protected Body getPhysicalBody() {
        // TODO Auto-generated method stub
        return this.physicalBody;
    }

    public final double getAngle() {
        return this.angle;
    }

}
