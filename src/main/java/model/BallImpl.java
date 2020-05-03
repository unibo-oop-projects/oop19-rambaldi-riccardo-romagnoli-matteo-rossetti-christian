package model;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;

public class BallImpl implements Ball {

    private static final double BALL_RADIUS = 10;
    private static final double BALL_RESTITUTION = 0.8;

    private static final double MIN_MOVMENT = 1;

    private Body physicalBody;
    private boolean out;
    private boolean ready;
    private boolean stuck;

    public BallImpl(final Pair<Double, Double> position) {
        this.setPhysicalBody(position);
        this.out = false;
        this.ready = false;
        this.stuck = false;
    }

    @Override
    public void update() {
        this.out = this.checkIfOut();
        this.stuck = this.checkIfStuck();
    }

    @Override
    public Pair<Double, Double> getPosition() {
        Vector2 ballCentre = this.physicalBody.getWorldCenter();
        return Pair.of(ballCentre.x, ballCentre.y);
    }

    @Override
    public List<Double> getMeasure() {
        return List.of(BALL_RADIUS);
    }

    protected final Body getPhysicalBody() {
        return this.physicalBody;
    }

    @Override
    public boolean isOut() {
        return this.out;
    }

    @Override
    public boolean isReadyToLaunch() {
        return this.ready;
    }

    protected final void setReadyToLaunch(final boolean r) {
        this.ready = r;
        this.physicalBody.setActive(!r);
    }

    protected final void move(final Pair<Double, Double> position) {
        Pair<Double, Double> currentPosition = this.getPosition();
        this.physicalBody.translate(new Vector2(
                                                    position.getLeft()  - currentPosition.getLeft(),
                                                    position.getRight() - currentPosition.getRight()
                                                )
                                    );
    }

    protected final void launch(final Pair<Double, Double> impulse) {
        this.physicalBody.applyImpulse(new Vector2(impulse.getLeft(), impulse.getRight()));
    }

    @Override
    public boolean isStuck() {
        return this.stuck;
    }

    private void setPhysicalBody(final Pair<Double, Double> position) {
        //set the shape
        Circle shape = new Circle(BALL_RADIUS);
        shape.translate(position.getLeft(), position.getRight());
        //set the fixture
        BodyFixture fixture = new BodyFixture(shape);
        fixture.setRestitution(BALL_RESTITUTION);
        //set the body
        this.physicalBody = new Body();
        this.physicalBody.addFixture(fixture);
        this.physicalBody.setMass(MassType.NORMAL);
        this.physicalBody.setBullet(true);
        this.physicalBody.setGravityScale(2);
    }

    private boolean checkIfOut() {
        return !this.physicalBody.isActive() && this.getPosition().getRight() < 0;
    }

    private boolean checkIfStuck() {
        return this.physicalBody.getChangeInPosition().getMagnitude() < MIN_MOVMENT;

    }

}
