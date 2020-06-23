package model.character;

import model.world.GameWorld;

/**
 * This is an implementation of {@link Character} interface.
 */
public class TheMoon implements Character {

    private static final double MOON_GRAVITY = 1.62;
    private final String name;

    public TheMoon() {
        this.name = "The Moon";
    }

    public final void usePower(final GameWorld world) {
        world.setGravity(MOON_GRAVITY);
    }

    public final String getName() {
        return this.name;
    }
}
