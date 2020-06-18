package view;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class BallLauncherRenderer {

    private static final double SCALE = 32; //TODO move scale in a view settings file
    private static final double BASE_RADIUS = 5;

    public BallLauncherRenderer() {
    }

    public final List<Node> render(final Pair<Double, Double> position, final List<Double> measure) {
        // Launcher base
        Circle base = new Circle(0, WorldSettings.WORLD_HEIGTH, BASE_RADIUS, Color.AQUAMARINE);
        // Launcher Tube
        double tubeWidth = measure.get(0);
        double tubeHeigth = measure.get(1);
        Rectangle tube = new Rectangle(tubeWidth * SCALE, tubeHeigth * SCALE);
        double angle = -Math.atan2(position.getRight() - WorldSettings.WORLD_HEIGTH, position.getLeft());
        tube.setX(position.getLeft()  + tubeHeigth / 2 * Math.cos(Math.PI - angle));
        tube.setY(position.getRight() + tubeHeigth / 2 * Math.sin(Math.PI - angle));
        tube.setRotate(90 - Math.toDegrees(angle));
        return List.of(base, tube);
    }

}
