// TODO: loadMap(); initialize(); update(); endGame();

package controller;

import model.Ball;
import model.BallImpl;
import model.Character
import model.GameWorld
import model.GameWorldImpl
/**
 * The implementation of {@link GameController} interface.
 */
public class GameControllerImpl implements GameController {

    private final BaseController baseController;
    private String mapChosen;
    private Character characterChosen;
    private GameWorld gameWorld;
    private Ball ball;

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
        this.mapChosen = mapChosen;
        this.characterChosen = characterChosen;
        this.loadMap();
    }

    /**
     * Loads the map from a file.
     */
    private void loadMap() {
        // TODO Auto-generated method stub

    }

    @Override
    public void initialize() {
        // TODO: implement the creation of objects in the stage
        this.gameWorld = new GameWorldImpl();
        this.ball = new BallImpl();
        this.gameWorld.addBall(this.ball);
    }

    @Override
    public void update(final double delta) {
        // TODO Auto-generated method stub

    }

    @Override
    public void endGame() {
        // TODO: maybe some improvements are needed
        this.baseController.startProgram();
    }

}
