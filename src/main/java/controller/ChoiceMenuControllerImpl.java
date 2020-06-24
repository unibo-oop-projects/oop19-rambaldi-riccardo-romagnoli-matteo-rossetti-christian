package controller;

import java.io.File;
import java.net.URISyntaxException;

import javafx.scene.control.ComboBox;
import model.character.Abra;
import model.character.BigBall;
import model.character.BigBucket;
import model.character.NoPower;
import model.character.TheMoon;

/**
 * This is the implementation of {@link ChoiceMenuController} interface.
 */
public class ChoiceMenuControllerImpl implements ChoiceMenuController {

    private final BaseController baseController;

    /**
     * ChoiceMenuController's constructor.
     * @param baseController
     *      The instance of BaseController.
     */
    public ChoiceMenuControllerImpl(final BaseController baseController) {
        this.baseController = baseController;
    }

    @Override
    public final void startHit(final String mapChosen, final String name, final String characterChosen) {
        this.baseController.startGame(mapChosen, name, characterChosen);
    }

    @Override
    public final void goBackHit() {
        this.baseController.startProgram();
    }

    @Override
    public final void setMapBox(final ComboBox<String> mapBox) {
        try {
            mapBox.getItems().addAll(new File(ClassLoader.getSystemResource("maps").toURI()).list());
        } catch (URISyntaxException syntExcept) {
            syntExcept.printStackTrace();
        }
    }

    @Override
    public final void setCharacterBox(final ComboBox<String> characterBox) {
        characterBox.getItems().add(new BigBucket().getName());
        characterBox.getItems().add(new BigBall().getName());
        characterBox.getItems().add(new TheMoon().getName());
        characterBox.getItems().add(new Abra().getName());
        characterBox.getItems().add(new NoPower().getName());
    }

}
