package model.world;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.dyn4j.dynamics.World;

import model.ball.Ball;
import model.balllaucher.BallLauncher;
import model.bucket.Bucket;
import model.obstacle.Obstacle;

public interface GameWorld {

    /**
     * Method to update all the components of the {@link GameWorld}.
     * @param elapsedTime time passed from the last update in seconds
     * @param mousePosition current position of the mouse; needed to update the position of the {@link BallLauncher}
     */
    void update(double elapsedTime, Pair<Double, Double> mousePosition);

    /**
     * Method to set the {@link Ball} of the {@link GameWorld}.
     * @param ball
     */
    void setBall(Ball ball);

    /**
     * Method to set the {@link Bucket} of the {@link GameWorld}.
     * @param bucket
     */
    void setBucket(Bucket bucket);

    /**
     * Method to set the gravity of the {@link GameWorld}'s physicalWorld.
     * @param gravity
     */
    void setGravity(double gravity);

    /**
     * Method to add many {@link Obstacles} to the {@link GameWorld}.
     * @param obstacles
     */
    void addObstacles(List<Obstacle> obstacles);

    /**
     * @return the {@link Ball} of the {@link GameWorld}
     */
    Ball getBall();

    /**
     * @return the {@link BallLauncher} of the {@link GameWorld}
     */
    BallLauncher getBallLauncher();

    /**
     * @return the {@link Bucket} of the {@link GameWorld}
     */
    Bucket getBucket();

    /**
     * @return a list of {@link Obstacle} that have been hit in the current turn 
     */
    List<Obstacle> getHitObstacles();

    /**
     * @return a list of {@link Obstacle} that have not been hit yet
     */
    List<Obstacle> getNotHitObstacles();

    /**
     * Method to set a new turn of the game.
     */
    void setNewTurn();

    /**
     * Reset the {@link GameWorld} to his initial state.
     */
    void resetWorld();

    /**
     * Method to remove from the {@link GameWolrd} all the {@link Obstacle} that have been hit.
     */
    void removeHitObstacles();

}
