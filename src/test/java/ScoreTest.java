import static org.junit.jupiter.api.Assertions.assertEquals;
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
        assertEquals(score.getCurrentScore(),
                (ObstacleBehaviour.BLU.getScore() + ObstacleBehaviour.BLU.getScore() * score.getMultiplier()) * bluelist.size());

        // Create a list of red obstacles
        List<Obstacle> redlist = IntStream.range(0, 23).mapToObj(i -> new CircularObstacle(Pair.of(i, i)))
                .peek(o -> o.setObstacleBehaviour(ObstacleBehaviour.RED)).collect(Collectors.toList());
        Score score2 = new ScoreImpl();

        score2.updateScore(redlist);

        assertEquals(score2.getMultiplier(), 10);

    }

}
