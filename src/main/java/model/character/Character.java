package model.character;

import model.world.GameWorld;

public interface Character {

    void usePower(GameWorld world);

    String getName();
}
