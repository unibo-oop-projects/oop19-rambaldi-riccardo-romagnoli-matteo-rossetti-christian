// TODO: drawBall(); drawBucket(); drawLauncher(); drawObstacles(); prepareStage();

package view;

import controller.BaseController;
import controller.GameController;
import controller.GameControllerImpl;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.StackPane;
import model.Character;
import javafx.stage.Stage;
/**
 * This is the implementation of {@link GameView} interface.
 */
public class GameViewImpl implements GameView {

    private static final double NANO_TO_BASE = 1.0e9;

    private String playerName;
    private Character characterChosen;
    private GameController gameController;
    private final Stage stage;
    private final StackPane root;

    /**
     * The constructor of GameViewImpl.
     * @param baseController
     *      The instance of base controller.
     * @param stage
     *      The main stage.
     * @param playerName
     *      The name chosen by the player.
     * @param mapChosen
     *      The map chosen by the player.
     * @param characterChosen
     *      The character chosen by the player.
     */
    public GameViewImpl(final BaseController baseController, final Stage stage, final String playerName, 
            final String mapChosen, final Character characterChosen) {
        this.playerName = playerName;
        this.characterChosen = characterChosen;
        this.stage = stage;
        this.root = new StackPane();
        this.stage.getScene().setRoot(this.root);
        this.gameController = new GameControllerImpl(baseController, mapChosen, characterChosen);
    }

    @Override
    public void initiateGame() {
        this.gameController.initialize();
        this.getGameLoop().start();
    }

    @Override
    public void terminateGame() {
        this.gameController.endGame();
    }


    private AnimationTimer getGameLoop() {

        return new AnimationTimer() {

            private long last = System.nanoTime();

            @Override
            public void handle(final long now) {
                double delta = (now - this.last) / NANO_TO_BASE;
                gameController.update(delta);
                this.last = now;
            }
        };
    }
}
