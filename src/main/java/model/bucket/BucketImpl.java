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
import view.ScaleSettings;

/**
 * The BucketImpl class implements the Bucket interface to create a bucket moving one side to the other of the stage. This class has two constructor: one which
 * creates a bucket with the given posisions of the vertices, while the other create a bucket with default vertices.
 */

public class BucketImpl implements Bucket {

    private double linearVelocity = 0.001;
    private static final double rectHeight = 0.1;

    private Body triangle;
    private Body rectangle;
    private PrismaticJoint joint;
    private List<Pair<Double, Double>> position;

    public BucketImpl(final List<Vector2> position) {
        this.position = new ArrayList<>();
        this.triangle = new Body();
        this.rectangle = new Body();
        position.forEach(o -> this.position.add(Pair.of(o.x, o.y)));
        double rectWidth = Math.sqrt(Math.pow(this.position.get(1).getRight() - this.position.get(4).getRight(), 2) 
                + Math.pow(this.position.get(1).getLeft() - this.position.get(4).getLeft(), 2));
        BodyFixture fix = new BodyFixture(new Triangle(new Vector2(this.position.get(0).getLeft(), this.position.get(0).getRight()),
                new Vector2(this.position.get(1).getLeft(), this.position.get(1).getRight()), 
                new Vector2(this.position.get(2).getLeft(), this.position.get(2).getRight())));
        BodyFixture fix1 = new BodyFixture(new Triangle(new Vector2(this.position.get(3).getLeft(), this.position.get(3).getRight()),
                new Vector2(this.position.get(4).getLeft(), this.position.get(4).getRight()),
                new Vector2(this.position.get(5).getLeft(), this.position.get(5).getRight())));
        BodyFixture fix2 = new BodyFixture(new Rectangle(rectWidth, rectHeight));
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

    public BucketImpl() {
        this.position = new ArrayList<>();
        this.triangle = new Body();
        this.rectangle = new Body();
        this.position.addAll(List.of(Pair.of(1., 3.5), Pair.of(1., 2.5), Pair.of(4., 2.5), Pair.of(-4., 2.5), Pair.of(-1., 2.5), Pair.of(-1., 3.5)));
        double rectWidth = Math.sqrt(Math.pow(this.position.get(1).getRight() - this.position.get(4).getRight(), 2) 
                + Math.pow(this.position.get(1).getLeft() - this.position.get(4).getLeft(), 2));
        BodyFixture fix = new BodyFixture(new Triangle(new Vector2(this.position.get(0).getLeft(), this.position.get(0).getRight()),
                new Vector2(this.position.get(1).getLeft(), this.position.get(1).getRight()), 
                new Vector2(this.position.get(2).getLeft(), this.position.get(2).getRight())));
        BodyFixture fix1 = new BodyFixture(new Triangle(new Vector2(this.position.get(3).getLeft(), this.position.get(3).getRight()),
                new Vector2(this.position.get(4).getLeft(), this.position.get(4).getRight()),
                new Vector2(this.position.get(5).getLeft(), this.position.get(5).getRight())));
        BodyFixture fix2 = new BodyFixture(new Rectangle(rectWidth, rectHeight));
        this.triangle.addFixture(fix);
        this.triangle.addFixture(fix1);
        this.rectangle.addFixture(fix2);
        this.triangle.getFixture(0).setRestitution(0.5);
        this.triangle.getFixture(1).setRestitution(0.5);
        this.rectangle.translate(0, this.position.get(1).getRight());
        this.triangle.setMass(MassType.INFINITE);
        this.rectangle.setMass(MassType.INFINITE);
        this.joint = new PrismaticJoint(rectangle, triangle, new Vector2(0, this.position.get(1).getRight() * ScaleSettings.SCALE), new Vector2(0, this.position.get(1).getRight() * ScaleSettings.SCALE));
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
        this.invertX(this.position);
        this.triangle.translate(new Vector2(linearVelocity, 0.));
        this.rectangle.translate(new Vector2(linearVelocity, 0.));
        Vector2 newPosition = this.rectangle.getChangeInPosition();
        this.position.clear();
        position.forEach(o -> this.position.add(Pair.of(newPosition.x + o.getLeft(), o.getRight()/* + newPosition.y*/)));
    }

    private void invertX(final List<Pair<Double, Double>> positions) {
        if (positions.get(0).getLeft() >= WorldSettings.WORLD_WIDTH / 2 || positions.get(4).getLeft() <= -WorldSettings.WORLD_WIDTH / 2) {
            this.linearVelocity = -this.linearVelocity;
        }
    }

}
