package model.balllaucher;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.geometry.Vector2;

import model.ball.Ball;
import model.world.WorldSettings;

public class BallLauncherImpl implements BallLauncher {

    private static final double LAUNCHER_WIDTH  = 10;
    private static final double LAUNCHER_HEIGHT = 15;

    private static final double LAUNCH_IMPULSE = 20;

    private Ball ball;
    private Pair<Double, Double> position;

    public BallLauncherImpl() {
        this.position = Pair.of(0., WorldSettings.WORLD_HEIGHT - LAUNCHER_HEIGHT);
    }

    @Override
    public void update(final Pair<Double, Double> mousePosition) {
        double angle = Math.atan(mousePosition.getRight() / (mousePosition.getLeft() - WorldSettings.WORLD_WIDTH / 2));
        Pair<Double, Double> newPosition = Pair.of(
                    0 - LAUNCHER_HEIGHT * Math.cos(angle),
                    WorldSettings.WORLD_HEIGHT - LAUNCHER_HEIGHT * Math.sin(angle)
        );
        this.position = newPosition;
        if (this.ball != null && this.ball.isReadyToLaunch()) {
            this.ball.move(this.position);
        }
    }

    @Override
    public void load(final Ball b) {
        this.ball = b;
        this.ball.move(this.position);
        this.ball.setReadyToLaunch(true);
    }

    @Override
    public void launch() {
        this.ball.setReadyToLaunch(false);
        Vector2 impulse = new Vector2(this.position.getLeft(), this.position.getRight());
        impulse.multiply(LAUNCH_IMPULSE / impulse.getMagnitude());
        this.ball.launch(impulse);
    }

    @Override
    public Pair<Double, Double> getPosition() {
        return this.position;
    }

    @Override
    public double getWidth() {
        return LAUNCHER_WIDTH;
    }

    @Override
    public double getHeight() {
        return LAUNCHER_HEIGHT;
    }

}
