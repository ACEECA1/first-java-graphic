package com.walid.starter;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Drop extends Entity {
    private final float speed = 2f;

    public Drop(Texture texture, float x, float y) {
        super(new Sprite(texture));
        this.type = EntityType.DROP;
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
