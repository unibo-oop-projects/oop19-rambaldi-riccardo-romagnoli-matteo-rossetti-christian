package view;

import java.util.List;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import model.ball.Ball;

public class BallRenderer {

    private static final Color BALL_COLOUR = Color.BLACK;

    public BallRenderer() {
    }

    public final List<Node> render(final Ball b) {
        double radius = b.getRadius() * ScaleSettings.SCALE;
        Circle ball = new Circle(b.getPosition().getLeft() * ScaleSettings.SCALE, b.getPosition().getRight() * ScaleSettings.SCALE, radius * ScaleSettings.SCALE, BALL_COLOUR);
        return List.of(ball);
    }

}
