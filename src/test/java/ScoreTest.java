/*import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.obstacle.CircularObstacle;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.score.Score;
import model.score.ScoreImpl;

class ScoreTest {

    @Test
    final void testUpdateScore() {

        // Create a list of blue obstacles
        List<Obstacle> bluelist = List.of(new CircularObstacle(Pair.of(1, 1)), new CircularObstacle(Pair.of(2, 2)));

        Score score = new ScoreImpl();
        score.updateScore(bluelist);
        assertEquals(score.getMultiplier(), 1);
        assertEquals(score.getCurrentScore(), ObstacleBehaviour.BLU.getScore() * bluelist.size() * score.getMultiplier());
        
        // Create a list of red obstacles
        Stream
       

    }

}
*/