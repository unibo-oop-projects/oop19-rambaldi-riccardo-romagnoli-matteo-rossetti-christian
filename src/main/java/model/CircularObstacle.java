package model;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;

public class CircularObstacle extends AbstractObstacle {

    private static final double GRAVITY = 50;

    private Body physicalBody;
    private boolean hit;
    private List<Double> radius;
    private Pair<Double, Double> position;
    private ObstacleBehaviour color;

    public CircularObstacle(final double radius, final Pair<Double, Double> position, final ObstacleBehaviour color) {
        this.position = Pair.of(position.getLeft(), position.getRight());
        this.radius.add(radius);
        this.physicalBody = new Body();
        this.color = color;

        BodyFixture fix = new BodyFixture(new Circle(this.radius.get(0)));
        this.physicalBody.addFixture(fix);
        this.physicalBody.setMass(MassType.INFINITE);
        this.physicalBody.translate(new Vector2(this.position.getLeft(), this.position.getRight()));
        this.physicalBody.setGravityScale(GRAVITY );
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
    protected Body getPhysicalBody() {
        // TODO Auto-generated method stub
        return this.physicalBody;
    }

    @Override
    public boolean hit() {
        // TODO Auto-generated method stub
        return this.hit;
    }

    @Override
    public List<Double> getMeasure() {
        // TODO Auto-generated method stub
        return this.radius;
    }

    @Override
    public ObstacleType getType() {
        // TODO Auto-generated method stub
        return ObstacleType.CIRCLE;
    }

}
