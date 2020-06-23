package view;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.geometry.Vector2;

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
        Rectangle tube = new Rectangle(tubeWidth, tubeHeigth);
        tube.setX(-tubeWidth / 2);
        tube.setY(WorldSettings.WORLD_HEIGHT * ScaleSettings.SCALE - tubeHeigth / 2);
        double angle = Math.atan2((launcher.getPosition().getRight() - WorldSettings.WORLD_HEIGHT), -launcher.getPosition().getLeft());
        tube.setRotate(Math.toDegrees(Math.PI / 2 - angle));
        tube.setTranslateX(-Math.cos(-angle) * tubeHeigth / 2);
        tube.setTranslateY(-Math.sin(-angle) * tubeHeigth / 2);
        return List.of(tube);
    }

}
