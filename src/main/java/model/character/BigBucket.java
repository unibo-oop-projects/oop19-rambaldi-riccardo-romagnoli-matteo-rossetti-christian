package model.character;

import java.util.List;

import org.dyn4j.geometry.Vector2;

import model.bucket.Bucket;
import model.bucket.BucketImpl;
import model.world.GameWorld;

public class BigBucket implements Character {

    private final String name;

    public BigBucket() {
        this.name = "Big Bucket";
    }

    @Override
    public void usePower(final GameWorld world) {

        Bucket bucket = new BucketImpl(List.of(new Vector2(1, 3.5), new Vector2(1, 2.5), new Vector2(8, 2.5),
                new Vector2(-8, 2.5), new Vector2(-1, 2.5), new Vector2(-1, 3.5)));
        world.setBucket(bucket);
    }

    @Override
    public String getName() {
        return this.name;
    }

}
