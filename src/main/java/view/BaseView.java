package view;

/**
 * BaseView setup the stage on which everything is drawn. This interface allows to show the main menu,
 * the choice menu, the leaderboard menu and the game screen.
 */
public interface BaseView {

    /**
     * Shows the main menu of the game.
     */
    void startMainMenu();

    /**
     * Shows the choice menu of the game.
     */
    void showChoiceMenu();

    /**
     * Shows the leaderboard of the game.
     */
    void showLeaderboard();
}
