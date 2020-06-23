package controller;

import java.io.File;
import java.net.URISyntaxException;

import model.character.BigBucket;
import model.character.Character;
import javafx.scene.control.ComboBox;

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
    public void startHit(final String mapChosen, final String name, final String characterChosen) {
        this.baseController.startGame(mapChosen, name, characterChosen);
    }

    @Override
    public void goBackHit() {
        this.baseController.startProgram();
    }

    @Override
    public void setMapBox(final ComboBox<String> mapBox) {
        try {
            mapBox.getItems().addAll(new File(ClassLoader.getSystemResource("maps").toURI()).list());
        } catch (URISyntaxException syntExcept) {
            syntExcept.printStackTrace();
        }
    }

    @Override
    public void setCharacterBox(final ComboBox<String> characterBox) {
        Character bigBucket = new BigBucket();
        characterBox.getItems().add(bigBucket.getName());
    }

}
