package view;

import com.sun.prism.paint.Paint;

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
        Rectangle rectangle = new Rectangle(obstacle.getMeasures().get(0) * ScaleSettings.SCALE, obstacle.getMeasures().get(1) * ScaleSettings.SCALE, this.getColor(obstacle));
        rectangle.setX((obstacle.getPosition().getLeft() - obstacle.getMeasures().get(0) / 2) * ScaleSettings.SCALE);
        rectangle.setY((obstacle.getPosition().getRight() - obstacle.getMeasures().get(1) / 2) * ScaleSettings.SCALE);
        rectangle.setRotate(obstacle.getMeasures().get(2));
        rectangle.setStroke(this.getColor(obstacle).darker());
        return rectangle;
    }

    private Circle CircleRenderer(final Obstacle obstacle) {
        Circle circle = new Circle(obstacle.getPosition().getLeft() * ScaleSettings.SCALE, obstacle.getPosition().getRight() * ScaleSettings.SCALE, obstacle.getMeasures().get(0) * ScaleSettings.SCALE, this.getColor(obstacle));
        circle.setStroke(this.getColor(obstacle).darker());
        return circle;
    }

    private Color getColor(final Obstacle obstacle) {
        Color color = null;
        switch (obstacle.getBehaviour()) {
            case BLU: 
                if (!obstacle.hit()) {
                    color = Color.BLUE;
                } else { 
                    color = Color.DODGERBLUE;
                }
            break;
            case GREEN:
                if (!obstacle.hit()) {
                    color = Color.GREEN;
                } else { 
                    color = Color.LIMEGREEN;
                }
            break;
            case PURPLE: 
                if (!obstacle.hit()) {
                    color = Color.PURPLE;
                } else { 
                    color = Color.MEDIUMPURPLE;
                }
            break;
            case RED: 
                if (!obstacle.hit()) {
                    color = Color.RED;
                } else { 
                    color = Color.DARKORANGE;
                }
            break;
            default:
                break;
      }
      return color;
    }
}
