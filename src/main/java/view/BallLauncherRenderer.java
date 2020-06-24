package view;

import java.util.List;

import javafx.scene.Node;
import javafx.scene.shape.Rectangle;
import model.balllaucher.BallLauncher;
import model.world.WorldSettings;

public class BallLauncherRenderer {

    public final List<Node> render(final BallLauncher launcher) {
        final double tubeWidth = launcher.getWidth() * ViewSettings.SCALE;
        final double tubeHeigth = launcher.getHeight() * ViewSettings.SCALE;
        final Rectangle tube = new Rectangle(tubeWidth, tubeHeigth);
        tube.setX(-tubeWidth / 2);
        tube.setY(WorldSettings.WORLD_HEIGHT * ViewSettings.SCALE - tubeHeigth / 2);
        final double angle = Math.atan2(launcher.getPosition().getRight() - WorldSettings.WORLD_HEIGHT, -launcher.getPosition().getLeft());
        tube.setRotate(Math.toDegrees(Math.PI / 2 - angle));
        tube.setTranslateX(-Math.cos(-angle) * tubeHeigth / 2);
        tube.setTranslateY(-Math.sin(-angle) * tubeHeigth / 2);
        return List.of(tube);
    }

}
