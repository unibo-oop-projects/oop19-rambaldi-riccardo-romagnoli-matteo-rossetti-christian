package model.bucket;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.joint.PrismaticJoint;

public interface Bucket {

    List<Pair<Double, Double>> getPositions();

    PrismaticJoint getPhysicalBody();

    boolean slamDunk();

    void update();
}
