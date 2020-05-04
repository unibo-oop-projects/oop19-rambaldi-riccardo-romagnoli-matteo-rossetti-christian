package controller;

import view.BaseView;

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
    public void startLeaderboard() {
        this.baseView.showLeaderboard();
    }

    @Override
    public void closeProgram() {
        System.exit(0);
    }

}
