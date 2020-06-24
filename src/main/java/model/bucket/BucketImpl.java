package model.bucket;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.joint.PrismaticJoint;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Rectangle;
import org.dyn4j.geometry.Triangle;
import org.dyn4j.geometry.Vector2;

import model.world.WorldSettings;

/**
 * The BucketImpl class implements the Bucket interface to create a bucket moving one side to the other of the stage. This class has two constructor: one which
 * creates a bucket with the given posisions of the vertices, while the other create a bucket with default vertices.
 */

public class BucketImpl implements Bucket {

    private double linearVelocity = 0.1;
    private static final double RECT_HEIGHT = 0.1;
    private static final double RECT_WIDTH = 2;
    private static final double BUCKET_WIDTH = 20;
    private static final double BUCKET_HEIGHT = 3;
    private Body triangle;
    private Body rectangle;
    private PrismaticJoint joint;
    private List<Pair<Double, Double>> position;

    public BucketImpl(final double bucketWidth) {
        this.position = new ArrayList<>();
        this.triangle = new Body();
        this.rectangle = new Body(); 
        this.position.addAll(List.of(
                Pair.of(RECT_WIDTH / 2, BUCKET_HEIGHT), Pair.of(RECT_WIDTH / 2, 0.), Pair.of(bucketWidth / 2, 0.), 
                Pair.of(-bucketWidth / 2, 0.), Pair.of(-RECT_WIDTH / 2, 0.), Pair.of(-RECT_WIDTH / 2, BUCKET_HEIGHT)
        ));
        this.createPhysicalBody();
    }

    public BucketImpl() {
        this(BUCKET_WIDTH);
    }

    private void createPhysicalBody() {
        BodyFixture fix = new BodyFixture(new Triangle(new Vector2(this.position.get(0).getLeft(), this.position.get(0).getRight()),
                new Vector2(this.position.get(1).getLeft(), this.position.get(1).getRight()), 
                new Vector2(this.position.get(2).getLeft(), this.position.get(2).getRight())));
        BodyFixture fix1 = new BodyFixture(new Triangle(new Vector2(this.position.get(3).getLeft(), this.position.get(3).getRight()),
                new Vector2(this.position.get(4).getLeft(), this.position.get(4).getRight()),
                new Vector2(this.position.get(5).getLeft(), this.position.get(5).getRight())));
        BodyFixture fix2 = new BodyFixture(new Rectangle(RECT_WIDTH, RECT_HEIGHT));
        this.triangle.addFixture(fix);
        this.triangle.addFixture(fix1);
        this.rectangle.addFixture(fix2);
        this.triangle.getFixture(0).setRestitution(0.5);
        this.triangle.getFixture(1).setRestitution(0.5);
        this.rectangle.translate(0, this.position.get(1).getRight());
        this.triangle.setMass(MassType.INFINITE);
        this.rectangle.setMass(MassType.INFINITE);
        this.joint = new PrismaticJoint(rectangle, triangle, new Vector2(0, this.position.get(1).getRight()), new Vector2(0, this.position.get(1).getRight()));
    }

    @Override
    public final List<Pair<Double, Double>> getPositions() {
        return this.position;
    }

    @Override
    public final PrismaticJoint getPhysicalBody() {
        return this.joint;
    }

    @Override
    public final boolean slamDunk() {
        boolean isHit = !this.joint.getBody1().getContacts(false).isEmpty();
        this.joint.getBody1().getContacts(false).clear();
        return isHit;
    }

    @Override
    public final void update() {
        List<Pair<Double, Double>> position = List.copyOf(this.position);
        this.invertX(position);
        this.triangle.translate(new Vector2(linearVelocity, 0.));
        this.rectangle.translate(new Vector2(linearVelocity, 0.));
        this.position.clear();
        position.forEach(o -> this.position.add(Pair.of(o.getLeft() + linearVelocity, o.getRight())));
    }

    private void invertX(final List<Pair<Double, Double>> positions) {
        if (positions.get(2).getLeft() >= WorldSettings.WORLD_WIDTH / 2 || positions.get(3).getLeft() <= -WorldSettings.WORLD_WIDTH / 2) {
            this.linearVelocity = -this.linearVelocity;
        }
    }

}
