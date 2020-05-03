package controller;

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
     * Closes the program.
     */
    void closeProgram();
}
