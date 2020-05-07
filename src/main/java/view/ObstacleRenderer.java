package view;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class ObstacleRenderer {

    public static final double SCALE = 32;

    public ObstacleRenderer() {

    }

    public final Rectangle RectangleRenderer(final double height, final double width, final Pair<Double, Double> position, final double angle, final Color color) {
        Rectangle rectangle = new Rectangle(width * SCALE, height * SCALE, color);
        rectangle.setX(((position.getLeft() - width) / 2) * SCALE);
        rectangle.setY(((position.getRight() - height) / 2) * SCALE);
        return rectangle;
    }

    public final Circle CircleRenderer(final double radius, final Pair<Double, Double> position, final Color color) {
        Circle circle = new Circle(((position.getLeft() - radius) / 2) * SCALE, ((position.getRight() - radius) / 2) * SCALE, radius * SCALE, color);
        return circle;
    }

}
