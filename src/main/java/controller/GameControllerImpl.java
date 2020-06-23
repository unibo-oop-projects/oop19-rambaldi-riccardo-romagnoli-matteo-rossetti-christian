package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import javafx.scene.Group;
import model.character.BigBall;
import model.character.BigBucket;
import model.character.Character;
import model.obstacle.CircularObstacle;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.RectangularObstacle;
import model.score.Score;
import model.score.ScoreImpl;
import model.world.GameWorld;
import model.world.GameWorldImpl;

import org.apache.commons.lang3.tuple.Pair;

import view.BallLauncherRenderer;
import view.BallRenderer;
import view.BucketRenderer;
import view.ObstacleRenderer;
/**
 * The implementation of {@link GameController} interface.
 */
public class GameControllerImpl implements GameController {

    private static final int NUMBER_OF_BALLS = 9;
    private static final int NUM_RED_OBSTACLES = 25;
    private static final int NUM_GREEN_OBSTACLES = 1;
    private static final int NUM_PURPLE_OBSTACLES = 1;
    private static final String SEP = File.separator;

    private final BaseController baseController;
    private final String mapChosen;
    private final Character characterChosen;
    private GameWorld gameWorld;
    private final Score score;
    private final ObstacleRenderer obstacleRenderer;
    private final BallLauncherRenderer ballLauncherRenderer;
    private final BucketRenderer bucketRenderer;
    private final BallRenderer ballRenderer;
    private boolean gameOver;
    private Pair<Double, Double> mousePosition;
    private int ballsRemaining;
    private boolean powerActive;
    private int redsRemaining;

    /**
     * GameController's constructor.
     * @param baseController
     *      The instance of BaseController.
     * @param mapChosen
     *      The map chosen by the player.
     * @param characterChosen
     *      The character chosen by the player.
     */
    public GameControllerImpl(final BaseController baseController, final String mapChosen, final String characterChosen) {
        this.baseController = baseController;
        this.characterChosen = this.initializeCharacter(characterChosen);
        this.mapChosen = mapChosen;
        this.score = new ScoreImpl();
        this.obstacleRenderer = new ObstacleRenderer();
        this.ballLauncherRenderer = new BallLauncherRenderer();
        this.bucketRenderer = new BucketRenderer();
        this.ballRenderer = new BallRenderer();
        this.gameOver = false;
        this.ballsRemaining = NUMBER_OF_BALLS;
        this.mousePosition = Pair.of(0.0, 0.0);
        this.powerActive = false;
        this.redsRemaining = 0;
    }

    private Character initializeCharacter(final String characterChosen) {
        if (characterChosen.equals("Big Bucket")) {
            return new BigBucket();
        } else if (characterChosen.equals("Big Ball")) {
            return new BigBall();
        }
        return null;
    }

    @Override
    public final void initialize() {
        final List<Obstacle> obstacleList = this.loadMap(this.mapChosen);
        this.gameWorld = new GameWorldImpl();
        this.gameWorld.addObstacles(obstacleList);
        this.gameWorld.setNewTurn();
    }

    private List<Obstacle> loadMap(final String mapChosen) {
        final List<Obstacle> obstaclesList = new LinkedList<>();
        final List<Obstacle> readyObstaclesList = new LinkedList<>();
        final InputStream in = ClassLoader.getSystemResourceAsStream("maps" + SEP + mapChosen);

        try (BufferedReader r = new BufferedReader(new InputStreamReader(in))) {
            String line = null;
            while ((line = r.readLine()) != null) {
                final String[] obstacleParameters = line.split(",");
                final Double posX = Double.parseDouble(obstacleParameters[1]);
                final Double posY = Double.parseDouble(obstacleParameters[2]);

                if (obstacleParameters[0].equals("C")) {
                    obstaclesList.add(new CircularObstacle(Pair.of(posX, posY)));
                } else {
                    final Double angle = Double.parseDouble(obstacleParameters[3]);
                    obstaclesList.add(new RectangularObstacle(Pair.of(posX, posY), angle));
                }
            }

            in.close();
            this.setObstaclesBehaviour(obstaclesList, readyObstaclesList);
        } catch (IOException exc) {
            exc.printStackTrace();
        }
        return readyObstaclesList;
    }

    private void setObstaclesBehaviour(final List<Obstacle> obstaclesList, final List<Obstacle> readyObstaclesList) {
        assignBehaviour(obstaclesList, readyObstaclesList, ObstacleBehaviour.RED, NUM_RED_OBSTACLES);
        assignBehaviour(obstaclesList, readyObstaclesList, ObstacleBehaviour.GREEN, NUM_GREEN_OBSTACLES);
        assignBehaviour(obstaclesList, readyObstaclesList, ObstacleBehaviour.PURPLE, NUM_PURPLE_OBSTACLES);
        readyObstaclesList.addAll(obstaclesList);
    }
    /*
     * Assigns the behaviour to a specified obstacle selected randomly from the original list
     * and moves it to a list which contains all obstacles with the correct behaviour.
     */
    private void assignBehaviour(final List<Obstacle> obstaclesList, final List<Obstacle> readyObstaclesList,
                                 final ObstacleBehaviour behaviour, final int numObstacles) {
        for (int i = numObstacles; i > 0; i--) {
            final int n = new Random().nextInt(obstaclesList.size());
            final Obstacle o = obstaclesList.get(n);
            o.setObstacleBehaviour(behaviour);
            readyObstaclesList.add(o);
            obstaclesList.remove(o);
        }
    }

    @Override
    public final void update(final double delta) {
        this.gameWorld.update(delta, this.mousePosition);
        if (!this.powerActive) {
            this.gameWorld.getHitObstacles().forEach(o -> {
                if (o.getBehaviour() == ObstacleBehaviour.GREEN) {
                    this.powerActive = true;
                    this.characterChosen.usePower(this.gameWorld);
                }
            });
        }
        if (this.gameWorld.getBall().isStuck()) {
            this.cleanObstacles();
        }
        if (this.isTurnOver()) {
            if (!this.gameWorld.getHitObstacles().isEmpty()) {
                this.cleanObstacles();
            }
            if (this.powerActive) {
                this.powerActive = false;
            }
            if (!this.gameWorld.getBucket().slamDunk()) {
                this.ballsRemaining -= 1;
            }
            if (this.ballsRemaining == 0 || this.allRedsAreGone()) {
                this.gameOver = true;
            } else {
                this.gameWorld.setNewTurn();
            }
        }
    }

    private void cleanObstacles() {
        this.score.updateScore(this.gameWorld.getHitObstacles());
        this.gameWorld.removeHitObstacles();
    }

    private boolean isTurnOver() {
        return this.gameWorld.getBall().isOut() || this.gameWorld.getBucket().slamDunk();
    }

    private boolean allRedsAreGone() {
        this.redsRemaining = 0;
        this.gameWorld.getNotHitObstacles().forEach(o -> {
            if (o.getBehaviour() == ObstacleBehaviour.RED) {
                this.redsRemaining += 1;
            }
        });
        return this.redsRemaining == 0;
    }

    @Override
    public final void endGame(final String playerName) {
        this.score.saveScore(playerName);
        this.baseController.startProgram();
    }

    @Override
    public final void render(final Group gameContainer) {
        gameContainer.getChildren().clear();
        gameContainer.getChildren().addAll(this.ballLauncherRenderer.render(this.gameWorld.getBallLauncher()));
        gameContainer.getChildren().addAll(this.ballRenderer.render(this.gameWorld.getBall()));
        gameContainer.getChildren().addAll(this.bucketRenderer.render(this.gameWorld.getBucket()));
        this.gameWorld.getNotHitObstacles().forEach(o -> gameContainer.getChildren().addAll(this.obstacleRenderer.render(o)));
    }

    @Override
    public final boolean isGameOver() {
        return this.gameOver;
    }

    @Override
    public final int getScore() {
        return this.score.getCurrentScore();
    }

    @Override
    public final int getMultiplier() {
        return this.score.getMultiplier();
    }

    @Override
    public final void setMousePosition(final Double posX, final Double posY) {
        this.mousePosition = Pair.of(posX, posY);
    }

    @Override
    public final void launchBall() {
        this.gameWorld.getBallLauncher().launch();
    }
}
