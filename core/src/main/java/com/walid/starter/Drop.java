package com.walid.starter;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Drop extends Entity {
    private final float speed = 2f;

    public Drop(Sprite sprite, float x, float y) {
        super(sprite);
        this.sprite.setSize(1, 1);
        this.sprite.setPosition(x, y);
    }

    @Override
    public void update(float delta) {
        sprite.translateY(-speed * delta);
        updateBounds();
    }

    public boolean isOffScreen() {
        return sprite.getY() < -sprite.getHeight();
    }

    @Override
    public void draw(SpriteBatch batch) {
        sprite.draw(batch);
    }
}
