package com.walid.starter;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.g2d.Sprite;

public abstract class Entity {
    protected Sprite sprite;
    protected Rectangle bounds;
    protected boolean alive = true;

    public Entity(Sprite sprite) {
        this.sprite = new Sprite(sprite);
        this.bounds = new Rectangle();
        updateBounds();
    }

    public abstract void update(float delta);
    public abstract void draw(SpriteBatch batch);

    protected void updateBounds() {
        bounds.set(sprite.getX(), sprite.getY(), sprite.getWidth(), sprite.getHeight());
    }

    public Rectangle getBounds() { return bounds; }
    public boolean isAlive() { return alive; }
    public void destroy() { alive = false; }
}
