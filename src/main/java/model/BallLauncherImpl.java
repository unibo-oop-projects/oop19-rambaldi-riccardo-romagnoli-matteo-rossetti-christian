package model;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

public class BallLauncherImpl implements BallLauncher {

    private static final double LAUNCHER_WIDTH  = 10;
    private static final double LAUNCHER_HEIGTH = 15;

    private BallImpl ball;
    private Pair<Double, Double> position;

    public BallLauncherImpl() {
        this.position = Pair.of(0., 0.);
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub

    }

    @Override
    public void load(final BallImpl b) {
        this.ball = b;
        this.ball.move(this.getPosition());
        this.ball.setReadyToLaunch(true);
    }

    @Override
    public void launch() {
        this.ball.setReadyToLaunch(false);
//        this.ball.launch(); TODO
    }

    @Override
    public Pair<Double, Double> getPosition() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Double> getMeasure() {
        return List.of(LAUNCHER_WIDTH, LAUNCHER_HEIGTH);
    }

}
