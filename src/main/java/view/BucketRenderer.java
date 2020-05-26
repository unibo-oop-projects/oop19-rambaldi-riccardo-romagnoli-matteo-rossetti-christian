package view;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class BucketRenderer {

    public static final double SCALE = 32;

    public final Pair<Polygon, Polygon> renderBucket(final List<Pair<Double, Double>> position) {
        Polygon triangle = new Polygon((position.get(0).getLeft()) * SCALE, (position.get(0).getRight()) * SCALE, position.get(1).getLeft() * SCALE,
                (position.get(1).getRight()) * SCALE, position.get(2).getLeft() * SCALE, (position.get(2).getRight()) * SCALE);
        Polygon triangle1 = new Polygon(position.get(3).getLeft() * SCALE, (position.get(3).getRight()) * SCALE, position.get(4).getLeft() * SCALE,
                (position.get(4).getRight()) * SCALE, position.get(5).getLeft() * SCALE, (position.get(5).getRight()) * SCALE);
        triangle.setFill(Color.ROYALBLUE);
        triangle1.setFill(Color.ROYALBLUE);
        return Pair.of(triangle, triangle1);
    }
}
