package model.balllaucher;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.geometry.Vector2;

import model.WorldSettings;
import model.ball.Ball;

public class BallLauncherImpl implements BallLauncher {

    private static final double LAUNCHER_WIDTH  = 10;
    private static final double LAUNCHER_HEIGTH = 15;

    private static final double LAUNCH_IMPULSE = 20;

    private Ball ball;
    private Pair<Double, Double> position;

    public BallLauncherImpl() {
        this.position = Pair.of(0., WorldSettings.WORLD_HEIGHT - LAUNCHER_HEIGTH);
    }

    @Override
    public void update(final Pair<Double, Double> mousePosition) {
        Vector2 newPosition = new Vector2(mousePosition.getLeft(), mousePosition.getRight());
        newPosition.multiply(LAUNCHER_HEIGTH / newPosition.getMagnitude());
        this.position = Pair.of(newPosition.x, newPosition.y + WorldSettings.WORLD_HEIGHT);
    }

    @Override
    public void load(final Ball b) {
        this.ball = b;
        this.ball.move(this.getPosition());
        this.ball.setReadyToLaunch(true);
    }

    @Override
    public void launch() {
        this.ball.setReadyToLaunch(false);
        Vector2 impulse = new Vector2(this.getPosition().getLeft(), this.getPosition().getRight());
        impulse.multiply(LAUNCH_IMPULSE / impulse.getMagnitude());
        this.ball.launch(impulse);
    }

    @Override
    public Pair<Double, Double> getPosition() {
        return this.position;
    }

    @Override
    public List<Double> getMeasure() {
        return List.of(LAUNCHER_WIDTH, LAUNCHER_HEIGTH);
    }

}
