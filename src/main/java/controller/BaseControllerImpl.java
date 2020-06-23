package controller;

import view.BaseView;
import model.character.Character;

/**
 * This is the implementation of {@link BaseController} interface.
 */
public class BaseControllerImpl implements BaseController {

    private final BaseView baseView;

    /**
     * BaseController's constructor.
     * @param baseView
     *          The instance of BaseView.
     */
    public BaseControllerImpl(final BaseView baseView) {
        this.baseView = baseView;
    }

    @Override
    public void startProgram() {
        this.baseView.startMainMenu();
    }

    @Override
    public void startChoiceMenu() {
        this.baseView.showChoiceMenu();
    }

    @Override
    public void startGame(final String mapChosen, final String name, final Character characterChosen) {
        this.baseView.displayGame(mapChosen, name, characterChosen);
    }

    @Override
    public void startLeaderboard() {
        this.baseView.showLeaderboard();
    }

    @Override
    public void closeProgram() {
        System.exit(0);
    }
}
