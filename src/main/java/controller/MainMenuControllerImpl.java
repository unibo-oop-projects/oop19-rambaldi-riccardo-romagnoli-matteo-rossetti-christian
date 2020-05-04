package controller;

/**
 * This is the implementation of {@link MainMenuController} interface.
 */
public class MainMenuControllerImpl implements MainMenuController {

    private final BaseController baseController;

    /**
     * MainMenuController's constructor.
     * @param controller
     *      The instance of BaseController.
     */
    public MainMenuControllerImpl(BaseController baseController) {
        this.baseController = baseController;
    }
    @Override
    public void playHit() {
        this.baseController.startChoiceMenu();
    }

    @Override
    public void leaderboardHit() {
        this.baseController.startLeaderboard();
    }

}
