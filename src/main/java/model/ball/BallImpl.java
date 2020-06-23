package model.ball;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;

public class BallImpl implements Ball {

    private static final double BALL_RADIUS = 0.5;
    private static final double BALL_RESTITUTION = 0.8;

    private static final double MIN_MOVMENT = 1;

    private Body physicalBody;
    private boolean out;
    private boolean ready;
    private boolean stuck;

    /**
     * Constructor with custom dimension.
     * @param radius of the Ball
     */
    public BallImpl(final double radius) {
        this.setPhysicalBody(radius);
        this.out = false;
        this.ready = false;
        this.stuck = false;
    }

    /**
     * Constructor with default dimension.
     */
    public BallImpl() {
        this(BALL_RADIUS);
    }

    private void setPhysicalBody(final double radius) {
        //set the shape
        final Circle shape = new Circle(radius);
        //set the fixture
        final BodyFixture fixture = new BodyFixture(shape);
        fixture.setRestitution(BALL_RESTITUTION);
        //set the body
        this.physicalBody = new Body();
        this.physicalBody.addFixture(fixture);
        this.physicalBody.setMass(MassType.NORMAL);
        this.physicalBody.setBullet(true);
        this.physicalBody.setGravityScale(2);
    }

    @Override
    public void update() {
        this.out = this.checkIfOut();
        this.stuck = this.checkIfStuck();
    }

    @Override
    public void move(final Pair<Double, Double> position) {
        final Pair<Double, Double> currentPosition = this.getPosition();
        this.physicalBody.translate(new Vector2(
                                                    position.getLeft()  - currentPosition.getLeft(),
                                                    position.getRight() - currentPosition.getRight()
                                                )
                                    );
    }

    @Override
    public Pair<Double, Double> getPosition() {
        final Vector2 ballCentre = this.physicalBody.getWorldCenter();
        return Pair.of(ballCentre.x, ballCentre.y);
    }

    @Override
    public Double getRadius() {
        return this.physicalBody.getFixture(0).getShape().getRadius();
    }

    @Override
    public Body getPhysicalBody() {
        return this.physicalBody;
    }

    @Override
    public void setReadyToLaunch(final boolean r) {
        this.ready = r;
        this.physicalBody.setActive(!r);
    }

    @Override
    public boolean isReadyToLaunch() {
        return this.ready;
    }

    @Override
    public void launch(final Vector2 impulse) {
        this.physicalBody.applyImpulse(impulse);
    }

    @Override
    public boolean isOut() {
        return this.out;
    }

    private boolean checkIfOut() {
        return !this.physicalBody.isActive() && this.getPosition().getRight() < 0;
    }

    @Override
    public boolean isStuck() {
        return this.stuck;
    }

    private boolean checkIfStuck() {
        return this.physicalBody.getChangeInPosition().getMagnitude() < MIN_MOVMENT;

    }

}
