package model;

import org.dyn4j.dynamics.World;

public interface Character {

    void usePower(World world);

    String getName();
}
