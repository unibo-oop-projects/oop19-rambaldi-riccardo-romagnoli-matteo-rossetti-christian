package model.balllaucher;

import org.apache.commons.lang3.tuple.Pair;

import model.ball.Ball;

public interface BallLauncher {

    /**
     * Method to update the status of the BallLauncher.
     * @param mousePosition
     */
    void update(Pair<Double, Double> mousePosition);

    /**
     * @param b the ball that has to be launched
     */
    void load(Ball b);

    /**
     * Method to launch the ball.
     */
    void launch();

    /**
     * @return the position of the mouth of the launcher
     */
    Pair<Double, Double> getPosition();

    /**
     * @return the width of the launcher
     */
    double getWidth();

    /**
     * @return the height of the launcher
     */
    double getHeight();
}
