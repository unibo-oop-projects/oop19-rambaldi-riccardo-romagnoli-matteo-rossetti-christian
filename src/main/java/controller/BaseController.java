package controller;

import model.character.Character;
/**
 * BaseController is the controller associated to BaseView. It allows the communication between the base view
 * and all the menus in order to change them as needed. It also has to start and close the program.
 */
public interface BaseController {

    /**
     * Starts the program.
     */
    void startProgram();

    /**
     * Starts the choice menu.
     */
    void startChoiceMenu();

    /**
     * Starts the game.
     * @param mapChosen
     *      The map chosen by the player.
     * @param name
     *      The name of the player.
     */
    void startGame(String mapChosen, String name, Character characterChosen);

    /**
     * Starts the leaderboard.
     */
    void startLeaderboard();

    /**
     * Closes the program.
     */
    void closeProgram();
}
