package view;

import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import model.obstacle.Obstacle;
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
        double width = obstacle.getMeasures().get(0) * ViewSettings.SCALE;
        double height = obstacle.getMeasures().get(1) * ViewSettings.SCALE;
        double angle = obstacle.getMeasures().get(2);
        Rectangle rectangle = new Rectangle(width, height, this.getColor(obstacle));
        rectangle.setX((obstacle.getPosition().getLeft() * ViewSettings.SCALE) - width / 2);
        rectangle.setY((obstacle.getPosition().getRight() * ViewSettings.SCALE) - height / 2);
        rectangle.setRotate(angle);
        rectangle.setStroke(this.getColor(obstacle).darker());
        return rectangle;
    }

    private Circle CircleRenderer(final Obstacle obstacle) {
        Circle circle = new Circle(obstacle.getPosition().getLeft() * ViewSettings.SCALE, obstacle.getPosition().getRight() * ViewSettings.SCALE, obstacle.getMeasures().get(0) * ViewSettings.SCALE, this.getColor(obstacle));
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
