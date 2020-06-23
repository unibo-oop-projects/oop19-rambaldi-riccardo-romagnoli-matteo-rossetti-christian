package view;

import java.util.Objects;
import java.util.Optional;

// import java.io.File;

import controller.BaseController;
import controller.ChoiceMenuController;
import controller.ChoiceMenuControllerImpl;
import model.character.Character;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * This is the implementation of {@link ChoiceMenuView} interface.
 */
public class ChoiceMenuViewImpl implements ChoiceMenuView {

    private final ChoiceMenuController menuController;
    private final Stage stage;
    private final Pane pane;
    private final TextField nameField;
    private final ComboBox<String> mapBox;
    private final ComboBox<String> characterBox;
    private final Button startButton;
    private final Button goBackButton;

    /**
     * ChoiceMenuView's constructor.
     * 
     * @param baseController
     *                           The instance of BaseController.
     * @param stage
     *                           The main stage.
     */
    public ChoiceMenuViewImpl(final BaseController baseController, final Stage stage) {
        this.menuController = new ChoiceMenuControllerImpl(baseController);
        this.stage = stage;
        this.pane = new Pane();
        this.stage.getScene().setRoot(this.pane);
        this.nameField = new TextField();
        this.mapBox = new ComboBox<>();
        this.characterBox = new ComboBox<>();
        this.startButton = new Button("START!");
        this.goBackButton = new Button("Back");
    }

    public final void show() {
        this.setupElementsPosition();
        this.menuController.setMapBox(this.mapBox);
        this.menuController.setCharacterBox(this.characterBox);
        this.startButton.setOnMouseClicked(e -> {
            if (this.nameField.getText().isBlank() || this.nameField.getText().contains(" ")) {
                Alert alert = new Alert(AlertType.ERROR, "Warning: your name cannot contain white spaces");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    alert.close();
                }
                throw new IllegalArgumentException();
            } else if (Objects.isNull(this.mapBox.getValue())) {
                Alert alert = new Alert(AlertType.ERROR, "Warning: you must choose a map");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    alert.close();
                }
                throw new NullPointerException();
            } else if (Objects.isNull(this.characterBox.getValue())) {
                Alert alert = new Alert(AlertType.ERROR, "Warning: you must choose a character");
                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    alert.close();
                }
                throw new NullPointerException();
            } else {
                try {
                    this.menuController.startHit(this.mapBox.getValue(), this.nameField.getText(), this.characterBox.getValue());
                } catch (NullPointerException exc) {
                    exc.printStackTrace();
                }
            }
        });
        this.goBackButton.setOnMouseClicked(e -> this.menuController.goBackHit());
        this.pane.getChildren().addAll(this.nameField, this.mapBox, this.characterBox, this.startButton, this.goBackButton);
    }

    /**
     * Puts the elements in a fixed position.
     */
    private void setupElementsPosition() {
        this.nameField.setTranslateX(this.stage.getWidth() / 2);
        this.nameField.setTranslateY(this.stage.getHeight() / 4);
        this.mapBox.setTranslateX(this.stage.getWidth() / 2);
        this.mapBox.setTranslateY(this.stage.getHeight() / 3);
        this.characterBox.setTranslateX(this.stage.getWidth() / 2);
        this.characterBox.setTranslateY(this.stage.getHeight() / 2);
        this.startButton.setTranslateX(this.stage.getWidth() / 2);
        this.startButton.setTranslateY(2 * this.stage.getHeight() / 3);
    }

}
