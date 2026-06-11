package com.walid.starter;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

public class EntityManager {
    private final Array<Entity> allEntities = new Array<>();
    private final Array<Bucket> buckets = new Array<>();
    private final Array<Drop> drops = new Array<>();
    private final Sound dropSound;
    private int missedCount;
    private int caughtCount;

    public EntityManager(Sound dropSound) {
        this.dropSound = dropSound;
    }

    public void addEntity(Entity entity) {
        allEntities.add(entity);
        if (entity instanceof Bucket b) buckets.add(b);
        else if (entity instanceof Drop d) drops.add(d);
    }

    public int update(float delta) {
        missedCount = 0;
        for (Entity entity : allEntities) entity.update(delta);
        checkCollisions();
        removeDeadEntities();
        return missedCount;
    }

    private void checkCollisions() {
        for (Bucket bucket : buckets) {
            for (Drop drop : drops) {
                if (!drop.isAlive()) continue;
                if (drop.isOffScreen()) {
                    drop.destroy();
                    missedCount++;
                } else if (bucket.getBounds().overlaps(drop.getBounds())) {
                    drop.destroy();
                    dropSound.play();
                    caughtCount++;
                }
            }
        }
    }

    private void removeDeadEntities() {
        for (int i = allEntities.size - 1; i >= 0; i--) {
            Entity e = allEntities.get(i);
            if (!e.isAlive()) {
                allEntities.removeIndex(i);
                if (e instanceof Bucket b) buckets.removeValue(b, true);
                else if (e instanceof Drop d) drops.removeValue(d, true);
            }
        }
    }

    public int getAndResetCaughtCount() {
        int count = caughtCount;
        caughtCount = 0;
        return count;
    }

    public void draw(SpriteBatch batch) {
        for (Entity entity : allEntities) entity.draw(batch);
    }
}
