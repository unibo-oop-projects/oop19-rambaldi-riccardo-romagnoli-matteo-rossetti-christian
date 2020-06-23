package view;

import java.util.List;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import model.bucket.Bucket;

public class BucketRenderer {

    /**
     * 
     * @param bucket
     * @return a {@link List} containing the two rendered triangle of the {@link Bucket}
     * 
     */
    public final List<Node> render(final Bucket bucket) {
        Polygon triangle = new Polygon(bucket.getPositions().get(0).getLeft() * ScaleSettings.SCALE, bucket.getPositions().get(0).getRight() * ScaleSettings.SCALE, bucket.getPositions().get(1).getLeft() * ScaleSettings.SCALE,
                bucket.getPositions().get(1).getRight() * ScaleSettings.SCALE, bucket.getPositions().get(2).getLeft() * ScaleSettings.SCALE, bucket.getPositions().get(2).getRight() * ScaleSettings.SCALE);
        Polygon triangle1 = new Polygon(bucket.getPositions().get(3).getLeft() * ScaleSettings.SCALE, bucket.getPositions().get(3).getRight() * ScaleSettings.SCALE, bucket.getPositions().get(4).getLeft() * ScaleSettings.SCALE,
                bucket.getPositions().get(4).getRight() * ScaleSettings.SCALE, bucket.getPositions().get(5).getLeft() * ScaleSettings.SCALE, bucket.getPositions().get(5).getRight() * ScaleSettings.SCALE);
        triangle.setFill(Color.ROYALBLUE);
        triangle1.setFill(Color.ROYALBLUE);
        return List.of(triangle, triangle1);
    }
}
