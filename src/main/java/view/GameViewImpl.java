// TODO: finish prepareStage()

package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import controller.BaseController;
import controller.GameController;
import controller.GameControllerImpl;
import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;
import model.character.Character;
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
    private final Group gameContainer;
    private final Group infoContainer;
    private Label playerLabel;
    private Label characterLabel;
    private Label scoreLabel;
    private Label multiplierLabel;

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
        this.setDimension();
        this.root = new StackPane();
        this.gameContainer = new Group();
        Scale s = new Scale(1, -1);
        Translate t = new Translate(this.stage.getHeight() / 2, this.stage.getHeight());
        this.gameContainer.getTransforms().addAll(s, t);
        this.infoContainer = new Group();
        Translate t2 = new Translate(this.stage.getHeight(), 0);
        this.infoContainer.getTransforms().add(t2);
        this.setupInfo();
        this.root.getChildren().addAll(this.gameContainer, this.infoContainer);
        this.stage.getScene().setRoot(this.root);
        this.gameController = new GameControllerImpl(baseController, mapChosen, characterChosen);
    }

    private void setupInfo() {
        this.playerLabel = new Label("Name: " + this.playerName);
        this.characterLabel = new Label("Character: " + this.characterChosen.getName());
        this.scoreLabel = new Label();
        this.multiplierLabel = new Label();
    }

    private void setDimension() {
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        this.stage.setHeight(size.getHeight());
        this.stage.setWidth(size.getWidth());
    }

    private void prepareStage() {
        // TODO translate the labels in the correct position;
        this.root.setOnMouseMoved(e -> this.gameController.setMousePosition(e.getSceneX(), e.getSceneY()));
        this.scoreLabel.setText("Score: " + this.gameController.getScore());
        this.multiplierLabel.setText("Multiplier: " + this.gameController.getMultiplier());
        this.infoContainer.getChildren().addAll(this.playerLabel, this.characterLabel, this.scoreLabel, this.multiplierLabel);
    }

    @Override
    public void initiateGame() {
        this.gameController.initialize();
        this.prepareStage();
        this.getGameLoop().start();
    }

    @Override
    public void terminateGame() {
        this.getGameLoop().stop();
        this.gameController.endGame(this.playerName);
    }

    private AnimationTimer getGameLoop() {
        return new AnimationTimer() {

            private long last = System.nanoTime();

            @Override
            public void handle(final long now) {
                double delta = (now - this.last) / NANO_TO_BASE;
                gameContainer.getChildren().clear();
                gameController.update(delta);
                gameController.render(gameContainer);
                scoreLabel.setText("" + gameController.getScore());
                multiplierLabel.setText("" + gameController.getMultiplier());
                if (gameController.isGameOver()) {
                    terminateGame();
                }
                this.last = now;
            }
        };
    }
}
