package view;

import java.awt.Toolkit;

import model.world.WorldSettings;

public final class ScaleSettings {

    private ScaleSettings() {
    }

    /**
     * Represents the measure to scale the model objects to be represented in the view.
     */
    public static final double SCALE = Toolkit.getDefaultToolkit().getScreenSize().getHeight() / WorldSettings.WORLD_HEIGHT; 

}
