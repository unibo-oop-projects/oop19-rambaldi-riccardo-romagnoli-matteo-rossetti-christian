package view;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import model.bucket.Bucket;

public class BucketRenderer {

    public static final double SCALE = 32;

    public final Pair<Polygon, Polygon> renderBucket(Bucket bucket) {
        Polygon triangle = new Polygon((bucket.getPositions().get(0).getLeft()) * SCALE, (bucket.getPositions().get(0).getRight()) * SCALE, bucket.getPositions().get(1).getLeft() * SCALE,
                (bucket.getPositions().get(1).getRight()) * SCALE, bucket.getPositions().get(2).getLeft() * SCALE, (bucket.getPositions().get(2).getRight()) * SCALE);
        Polygon triangle1 = new Polygon(bucket.getPositions().get(3).getLeft() * SCALE, (bucket.getPositions().get(3).getRight()) * SCALE, bucket.getPositions().get(4).getLeft() * SCALE,
                (bucket.getPositions().get(4).getRight()) * SCALE, bucket.getPositions().get(5).getLeft() * SCALE, (bucket.getPositions().get(5).getRight()) * SCALE);
        triangle.setFill(Color.ROYALBLUE);
        triangle1.setFill(Color.ROYALBLUE);
        return Pair.of(triangle, triangle1);
    }
}
