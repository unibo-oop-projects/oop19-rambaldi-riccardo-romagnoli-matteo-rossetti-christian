package view.renderer;

import java.util.List;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import model.ball.Ball;
import view.ViewSettings;

public class BallRenderer {

    private static final Color BALL_COLOUR = Color.BLACK;

    public final List<Node> render(final Ball b) {
        return List.of(new Circle(b.getPosition().getLeft() * ViewSettings.SCALE, b.getPosition().getRight() * ViewSettings.SCALE, b.getRadius() * ViewSettings.SCALE, BALL_COLOUR));
    }

}
