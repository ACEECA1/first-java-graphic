package com.walid.starter;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

public class EntityManager {
    private final Array<Entity> entities = new Array<>();
    private Bucket bucket;
    private final Sound dropSound;

    public EntityManager(Sound dropSound) {
        this.dropSound = dropSound;
    }

    public void addEntity(Entity entity) {
        if (entity instanceof Bucket) bucket = (Bucket) entity;
        entities.add(entity);
    }

    public void update(float delta) {
        for (Entity entity : entities) entity.update(delta);
        checkCollisions();
        removeDeadEntities();
    }

    private void checkCollisions() {
        if (bucket == null) return;
        for (Entity entity : entities) {
            if (entity instanceof Drop drop) {
                if (drop.isOffScreen()) {
                    drop.destroy();
                } else if (bucket.getBounds().overlaps(drop.getBounds())) {
                    drop.destroy();
                    dropSound.play();
                }
            }
        }
    }

    private void removeDeadEntities() {
        for (int i = entities.size - 1; i >= 0; i--) {
            if (!entities.get(i).isAlive()) entities.removeIndex(i);
        }
    }

    public void draw(SpriteBatch batch) {
        for (Entity entity : entities) entity.draw(batch);
    }
}
