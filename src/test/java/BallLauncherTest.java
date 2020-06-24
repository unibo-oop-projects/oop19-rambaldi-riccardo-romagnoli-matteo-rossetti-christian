import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;

import model.balllaucher.BallLauncher;
import model.balllaucher.BallLauncherImpl;
import model.world.WorldSettings;

class BallLauncherTest {

    @Test
    void updateLauncher() {
        final BallLauncher launcher = new BallLauncherImpl();
        launcher.update(Pair.of(-1., 0.));
        assertEquals(Pair.of(-launcher.getHeight(), WorldSettings.WORLD_HEIGHT), launcher.getPosition());
        launcher.update(Pair.of(1., 0.));
        assertEquals(Pair.of(launcher.getHeight(), WorldSettings.WORLD_HEIGHT), launcher.getPosition());
        launcher.update(Pair.of(0., 1.));
        assertEquals(Pair.of(0., WorldSettings.WORLD_HEIGHT - launcher.getHeight()), launcher.getPosition());
    }

}
