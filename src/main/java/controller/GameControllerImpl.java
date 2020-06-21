// TODO: update(); render(); the constructor by adding all the parameters.

package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import model.Ball;
import model.BallImpl;
import model.Character
import model.CircularObstacle;
import model.GameWorld
import model.GameWorldImpl
import model.Obstacle;
import model.ObstacleBehaviour;
import model.RectangularObstacle;
import model.Score;
import model.ScoreImpl;
/**
 * The implementation of {@link GameController} interface.
 */
public class GameControllerImpl implements GameController {

    private final BaseController baseController;
    private String mapChosen;
    private Character characterChosen;
    private GameWorld gameWorld;
    private Score score;

    /**
     * GameController's constructor.
     * @param baseController
     *      The instance of BaseController.
     * @param mapChosen
     *      The map chosen by the player.
     * @param characterChosen
     *      The character chosen by the player.
     */
    public GameControllerImpl(final BaseController baseController, final String mapChosen, final Character characterChosen) {
        this.baseController = baseController;
        this.characterChosen = characterChosen;
        this.mapChosen = mapChosen;
        this.score = new ScoreImpl();
    }

    /**
     * Loads the map from a file.
     * @return 
     *      The list containing all the objects that will be created.
     */
    private List<Obstacle> loadMap(final String mapChosen) {
        // TODO: finish by setting the behaviour
        List<Obstacle> obstaclesList = new LinkedList<>();
        File map = new File(ClassLoader.getSystemResource(mapChosen).toURI());
        try (final BufferedReader r = new BufferedReader(new FileReader(map))) {
            String line = null;
            while ((line = r.readLine()) != null) {
                String[] obstacleParameters = line.split(",");
                Double posX = Double.parseDouble(obstacleParameters[1]);
                Double posY = Double.parseDouble(obstacleParameters[2]);
                
                if (obstacleParameters[0].equals("C")) {
                    obstaclesList.add(new CircularObstacle(Pair.of(posX, posY)));
                } else {
                    List<Double> measures = new LinkedList<>();
                    Double angle = Double.parseDouble(obstacleParameters[3]);
                    obstaclesList.add(new RectangularObstacle(Pair.of(posX, posY), angle));
                }
            }

        } catch (Exception exc) {
            exc.printStackTrace();
        }

        return obstaclesList;
    }

    /**
     * Sets the color of the obstacle.
     * @param color
     *      The color assigned to the obstacle in the map file.
     * @return
     *      The color of the obstacle.
     */
    private ObstacleBehaviour setObstacleBehaviour(final String color) {
        // TODO: finish the implementation by adding the random
        switch (color) {
        case "red":
            return ObstacleBehaviour.RED;
        case "green":
            return ObstacleBehaviour.GREEN;
        case "purple":
            return ObstacleBehaviour.PURPLE;
        default:
            return ObstacleBehaviour.BLU;
        }
    }

    @Override
    public void initialize() {
        List<Obstacle> obstacleList = this.loadMap(this.mapChosen);
        this.gameWorld = new GameWorldImpl();
        Ball ball = new BallImpl();
        this.gameWorld.addBall(ball);
        this.gameWorld.addObstacles(obstacleList);
    }

    @Override
    public void update(final double delta) {
        // TODO updates everything in the world
        this.gameWorld.update();
    }

    @Override
    public void endGame(final String playerName) {
        this.score.saveScore(playerName);
        this.baseController.startProgram();
    }

    @Override
    public void render() {
        // TODO Add all the render methods

    }

    @Override
    public boolean isGameOver() {
        // TODO Auto-generated method stub
        return false;
    }

}
