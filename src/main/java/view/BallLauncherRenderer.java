package view;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import model.balllaucher.BallLauncher;
import model.world.WorldSettings;

public class BallLauncherRenderer {

    public BallLauncherRenderer() {
    }

    public final List<Node> render(final BallLauncher launcher) {
        double tubeWidth = launcher.getWidth() * ScaleSettings.SCALE;
        double tubeHeigth = launcher.getHeight() * ScaleSettings.SCALE;
        Pair<Double, Double> launcherPosition = Pair.of(launcher.getPosition().getLeft() * ScaleSettings.SCALE, launcher.getPosition().getRight() * ScaleSettings.SCALE);
        Rectangle tube = new Rectangle(tubeWidth, tubeHeigth);
        double angle = -Math.atan2(launcherPosition.getRight(), launcherPosition.getLeft());
        tube.setX(launcherPosition.getLeft()  + tubeHeigth / 2 * Math.cos(Math.PI - angle));
        tube.setY(launcherPosition.getRight() + tubeHeigth / 2 * Math.sin(Math.PI - angle));
        tube.setRotate(90 - Math.toDegrees(angle));
        return List.of(tube);
    }

}
