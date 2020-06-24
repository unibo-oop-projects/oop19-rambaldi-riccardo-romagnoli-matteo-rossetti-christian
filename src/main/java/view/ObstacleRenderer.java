package view;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.ObstacleType;

/**
 * The Obstacle Renderer class renders the obstacles.
 */

public class ObstacleRenderer {

    public ObstacleRenderer() {
    }

    /**
     * Renders the given obstacle, based on its shape.
     * @param obstacle to render.
     * @return the rendered obstacle ({@link Circle} or {@link Rectangle).
     */

    public final Node render(final Obstacle obstacle) {
        if (obstacle.getType().equals(ObstacleType.RECTANGLE)) {
            return this.RectangleRenderer(obstacle);
        } else {
            return this.CircleRenderer(obstacle);
        }
    }
 
    private Rectangle RectangleRenderer(final Obstacle obstacle) {
        Rectangle rectangle = new Rectangle(obstacle.getMeasures().get(0) * ScaleSettings.SCALE, obstacle.getMeasures().get(1) * ScaleSettings.SCALE, this.getColor(obstacle.getBehaviour()));
        rectangle.setX((obstacle.getPosition().getLeft() - obstacle.getMeasures().get(0) / 2) * ScaleSettings.SCALE);
        rectangle.setY((obstacle.getPosition().getRight() - obstacle.getMeasures().get(1) / 2) * ScaleSettings.SCALE);
        return rectangle;
    }

    private Circle CircleRenderer(final Obstacle obstacle) {
        Circle circle = new Circle(obstacle.getPosition().getLeft() * ScaleSettings.SCALE, obstacle.getPosition().getRight() * ScaleSettings.SCALE, obstacle.getMeasures().get(0) * ScaleSettings.SCALE, this.getColor(obstacle.getBehaviour()));
        return circle;
    }

    private Color getColor(final ObstacleBehaviour behaviour) {
        Color color = null;
        switch (behaviour) {
            case BLU: color = Color.BLUE;
            break;
            case GREEN: color = Color.GREEN;
            break;
            case PURPLE: color = Color.PURPLE;
            break;
            case RED: color = Color.RED;
            break;
            default:
                break;
        }
        return color;
    }
}
