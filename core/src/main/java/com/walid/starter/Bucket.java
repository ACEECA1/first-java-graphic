package com.walid.starter;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Bucket extends Entity {
    private final float speed = 4f;
    private final FitViewport viewport;
    private final Vector2 touchPos = new Vector2();

    public Bucket(Texture texture, FitViewport viewport) {
        super(new Sprite(texture));
        this.type = EntityType.BUCKET;
        this.viewport = viewport;
        this.sprite.setSize(1, 1);
        this.sprite.setPosition(
            viewport.getWorldWidth() / 2f - 0.5f,
            0.5f
        );
    }

    @Override
    public void update(float delta) {
        handleInput(delta);
        clampPosition();
        updateBounds();
    }

    private void handleInput(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT))
            sprite.translateX(speed * delta);
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))
            sprite.translateX(-speed * delta);
        if (Gdx.input.isTouched()) {
            touchPos.set(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(touchPos);
            sprite.setCenterX(touchPos.x);
        }
    }

    private void clampPosition() {
        float worldWidth = viewport.getWorldWidth();
        sprite.setX(MathUtils.clamp(sprite.getX(), 0, worldWidth - sprite.getWidth()));
    }

    @Override
    public void draw(SpriteBatch batch) {
        sprite.draw(batch);
    }
}
