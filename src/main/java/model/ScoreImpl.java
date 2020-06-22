package model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import model.obstacle.Obstacle;
import model.obstacle.ObstacleBehaviour;

/**
 * This is the implementation of {@link Score} interface.
 *
 */
public class ScoreImpl implements Score {

    private static final String SEP = File.separator;
    private static final int MULTIPLIER_X10 = 10;
    private static final int MULTIPLIER_X5 = 5;
    private static final int MULTIPLIER_X3 = 3;
    private static final int MULTIPLIER_X2 = 2;

    private final File file = new File(
            System.getProperty("user.home") + SEP + "tegole" + SEP + "leaderboard" + SEP + "leaderboard.txt");
    private final List<Pair<String, Integer>> scorelist;
    private int score;
    private int obstaclesHit;
    private int redObstaclesHit;
    private int multiplier;

    public ScoreImpl() {
        this.scorelist = new ArrayList<>();
        this.score = 0;
        this.obstaclesHit = 0;
        this.redObstaclesHit = 0;
        this.multiplier = 1;
    }

    @Override
    public void updateScore(final List<Obstacle> obstacles) {

        obstacles.forEach(o -> {
            this.obstaclesHit++;

            if (o.getBehaviour() == ObstacleBehaviour.RED) {
                this.redObstaclesHit++;
                this.setMuliplier();
            }
            this.score += o.getBehaviour().getScore() * this.multiplier;

        });
        this.score *= this.obstaclesHit;
        this.obstaclesHit = 0;
    }

    /**
     * This method calculates the multiplier value based on the number of red
     * obstacles hit
     */
    private void setMuliplier() {

        if (this.redObstaclesHit >= 22) {
            this.multiplier = MULTIPLIER_X10;
        } else if (this.redObstaclesHit >= 19) {
            this.multiplier = MULTIPLIER_X5;
        } else if (this.redObstaclesHit >= 15) {
            this.multiplier = MULTIPLIER_X3;
        } else if (this.redObstaclesHit >= 10) {
            this.multiplier = MULTIPLIER_X2;
        }
    }

    @Override
    public int getCurrentScore() {
        return this.score;
    }

    @Override
    public int getMultiplier() {
        return this.multiplier;
    }

    @Override
    public void saveScore(final String playerName) {

        this.scorelist.add(Pair.of(playerName, this.score));

        if (!file.exists()) {
            file.getParentFile().mkdirs();
        } else {
            this.sortLeaderboard();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            scorelist.forEach(p -> {
                try {
                    writer.write(p.getLeft() + " " + p.getRight() + "\n");
                } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            });
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    /**
     * This method sorts the leaderboard in descending order
     */
    private void sortLeaderboard() {
        try {
            Files.lines(file.toPath()).map(line -> line.split(" ")).map(array -> Pair.of(array[0], Integer.parseInt(array[1])))
                    .forEach(p -> scorelist.add(p));

        } catch (IOException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }

        scorelist.sort((o1, o2) -> o2.getRight() - o1.getRight());
    }

}
