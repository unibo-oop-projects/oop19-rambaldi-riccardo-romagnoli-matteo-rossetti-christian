package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import controller.BaseController;
import controller.BaseControllerImpl;
import model.character.Character;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * This is the implementation of {@link BaseView} interface.
 */
public class BaseViewImpl implements BaseView {

    private final Stage stage;
    private final Group root;
    private final Scene scene;
    private final BaseController controller;

    /**
     * BaseView's constructor.
     * 
     * @param stage
     *                  The main stage.
     */
    public BaseViewImpl(final Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Peggle");
        this.stage.setResizable(false);
        this.setMenuDimension();
        this.root = new Group();
        this.scene = new Scene(this.root);
        this.stage.setScene(scene);
        this.controller = new BaseControllerImpl(this);
        this.controller.startProgram();
        this.stage.show();
    }

    @Override
    public void startMainMenu() {
        MainMenuView mainMenu = new MainMenuViewImpl(this.controller, this.stage);
        mainMenu.showMenu();
    }

    @Override
    public void showChoiceMenu() {
        ChoiceMenuView choiceMenu = new ChoiceMenuViewImpl(this.controller, this.stage);
        choiceMenu.show();
    }

    @Override
    public void displayGame(final String mapChosen, final String name, final Character characterChosen) {
        GameView gameView = new GameViewImpl(this.controller, this.stage, name, mapChosen, characterChosen);
        gameView.initiateGame();
    }

    @Override
    public void showLeaderboard() {
        LeaderboardView leaderboard = new LeaderboardViewImpl(this.controller, this.stage);
        leaderboard.show();
    }

    private void setMenuDimension() {
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        this.stage.setHeight(size.getHeight() / 2);
        this.stage.setWidth(size.getWidth() / 2);
    }
}
