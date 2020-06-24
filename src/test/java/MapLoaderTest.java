import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.world.MapLoader;
import model.world.MapLoaderImpl;

public class MapLoaderTest {

    private static final int TWENTY_OBSTACLES = 20;
    private static final int NUM_RED_IN_TWENTY_OBSTACLES = 10;
    private static final int NUM_BLUE_IN_TWENTY_OBSTACLES = 8;
    private static final int NUM_GREEN_IN_TWENTY_OBSTACLES = 1;
    private static final int NUM_PURPLE_IN_TWENTY_OBSTACLES = 1;

    private int numRedObstacles;
    private int numBlueObstacles;
    private int numGreenObstacles;
    private int numPurpleObstacles;

    @Test
    void testMapLoader() {
        MapLoader mapLoader = new MapLoaderImpl();
        List<Obstacle> zeroObstacles = mapLoader.loadMap("testMap0Obstacles");
        assertEquals(0, zeroObstacles.size());

        List<Obstacle> twentyObstacles = mapLoader.loadMap("testMap20Obstacles");
        this.numRedObstacles = 0;
        this.numBlueObstacles = 0;
        this.numGreenObstacles = 0;
        this.numPurpleObstacles = 0;
        twentyObstacles.forEach(o -> {
            if (o.getBehaviour() == ObstacleBehaviour.RED) {
                this.numRedObstacles += 1;
            } else if (o.getBehaviour() == ObstacleBehaviour.PURPLE) {
                this.numPurpleObstacles += 1;
            } else if (o.getBehaviour() == ObstacleBehaviour.GREEN) {
                this.numGreenObstacles += 1;
            } else {
                this.numBlueObstacles += 1;
            }
        });
        assertEquals(TWENTY_OBSTACLES, twentyObstacles.size());
        assertTrue(this.numBlueObstacles == NUM_BLUE_IN_TWENTY_OBSTACLES);
        assertTrue(this.numGreenObstacles == NUM_GREEN_IN_TWENTY_OBSTACLES);
        assertTrue(this.numRedObstacles == NUM_RED_IN_TWENTY_OBSTACLES);
        assertTrue(this.numPurpleObstacles == NUM_PURPLE_IN_TWENTY_OBSTACLES);
    }
}
