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
        Polygon triangle = new Polygon(bucket.getPositions().get(0).getLeft() * ViewSettings.SCALE, bucket.getPositions().get(0).getRight() * ViewSettings.SCALE, bucket.getPositions().get(1).getLeft() * ViewSettings.SCALE,
                bucket.getPositions().get(1).getRight() * ViewSettings.SCALE, bucket.getPositions().get(2).getLeft() * ViewSettings.SCALE, bucket.getPositions().get(2).getRight() * ViewSettings.SCALE);
        Polygon triangle1 = new Polygon(bucket.getPositions().get(3).getLeft() * ViewSettings.SCALE, bucket.getPositions().get(3).getRight() * ViewSettings.SCALE, bucket.getPositions().get(4).getLeft() * ViewSettings.SCALE,
                bucket.getPositions().get(4).getRight() * ViewSettings.SCALE, bucket.getPositions().get(5).getLeft() * ViewSettings.SCALE, bucket.getPositions().get(5).getRight() * ViewSettings.SCALE);
        triangle.setFill(Color.ROYALBLUE);
        triangle1.setFill(Color.ROYALBLUE);
        return List.of(triangle, triangle1);
    }
}
