package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * TODO.
 */
public class BaseViewImpl implements BaseView {

    private final Stage stage;
    private final Group root;
    private final Scene scene;

    /**
     * BaseView's constructor.
     * @param stage
     *          The main stage.
     */
    public BaseViewImpl(final Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Peggle");
        this.setMenuDimension();
        this.root = new Group();
        this.scene = new Scene(this.root);
        this.stage.setScene(scene);
        this.stage.show();
    }

    @Override
    public void startMainMenu() {
        // TODO Auto-generated method stub

    }

    private void setMenuDimension() {
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        this.stage.setHeight(size.getHeight());
        this.stage.setWidth(size.getWidth());
    }
}
