package controller;

/**
 * This is the controller associated with GameView. It allows to create and update the world with its
 * components, it also manages the initialization and the end of the game.
 */
public interface GameController {

    /**
     * Initializes the world with its components.
     */
    void initialize();

    /**
     * Updates the world and its components.
     * @param delta
     *      The time passed after the previous update.
     */
    void update(double delta);

    /**
     * Returns to the main menu after the player wins or loses the game.
     */
    void endGame();
}
