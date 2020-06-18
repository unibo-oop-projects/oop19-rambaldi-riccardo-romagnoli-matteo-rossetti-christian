package view;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BallRender {

    private static final double SCALE = 32; //TODO move scale in a view settings file
    private static final Color BALL_COLOUR = Color.BLACK;

    public BallRender() {
    }

    public final List<Node> render(final Pair<Double, Double> position, final List<Double> measure) {
        double radius = measure.get(0);
        Circle ball = new Circle(position.getLeft() * SCALE, position.getRight() * SCALE, radius * SCALE, BALL_COLOUR);
        return List.of(ball);
    }

}
