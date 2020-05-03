package controller;

import view.BaseView;

/**
 * TODO.
 */
public class BaseControllerImpl implements BaseController {

    private final BaseView baseView;

    /**
     * BaseController's constructor.
     * @param baseView
     *          the instance of BaseView.
     */
    public BaseControllerImpl(final BaseView baseView) {
        this.baseView = baseView;
    }
    @Override
    public void startProgram() {
        this.baseView.startMainMenu();
    }
    @Override
    public void closeProgram() {
        System.exit(0);
    }

}
