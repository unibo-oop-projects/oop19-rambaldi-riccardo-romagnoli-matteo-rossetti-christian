/*import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.obstacle.CircularObstacle;
import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;
import model.obstacle.RectangularObstacle;
import model.score.Score;
import model.score.ScoreImpl;

class ScoreTest {

    @Test
    final void testUpdateScore() {

        // Create a list of blue obstacles
        List<Obstacle> bluelist = List.of(new CircularObstacle(Pair.of(1., 1.)), new RectangularObstacle(Pair.of(6., 6.), 45));

        Score score = new ScoreImpl();
        score.updateScore(bluelist);
        assertEquals(score.getMultiplier(), 1);
        assertEquals((ObstacleBehaviour.BLU.getScore() + ObstacleBehaviour.BLU.getScore()) * score.getMultiplier() * bluelist.size(), score.getCurrentScore());

        // Create a list of red obstacles
        List<Obstacle> redlist = Stream.iterate(0, i -> i + 1).limit(22)
                .map(i -> new CircularObstacle(Pair.of((double) i, (double) i)))
                .peek(o -> o.setObstacleBehaviour(ObstacleBehaviour.RED)).collect(Collectors.toList());
        Score score2 = new ScoreImpl();

        score2.updateScore(redlist);

        assertEquals(10, score2.getMultiplier());

    }

}
*/