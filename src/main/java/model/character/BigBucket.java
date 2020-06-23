package model.character;

import java.util.List;
import java.util.stream.Collectors;

import org.dyn4j.geometry.Vector2;

import model.bucket.Bucket;
import model.bucket.BucketImpl;
import model.world.GameWorld;

/**
 * This is the implementation of {@link Character} interface.
 *
 */

public class BigBucket implements Character {

    private final String name;

    public BigBucket() {
        this.name = "Big Bucket";
    }

    @Override
    public final void usePower(final GameWorld world) {

        final List<Vector2> list = world.getBucket().getPositions().stream().map(o -> new Vector2(o.getLeft(), o.getRight()))
                .collect(Collectors.toList());
        list.set(3, new Vector2(list.get(3).x * 2, list.get(3).y));
        list.set(4, new Vector2(list.get(4).x * 2, list.get(4).y));
        final Bucket bucket = new BucketImpl(list);

        world.setBucket(bucket);
    }

    @Override
    public final String getName() {
        return this.name;
    }

}
