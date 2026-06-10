package com.walid.starter;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Main extends ApplicationAdapter {
    private Assets assets;
    private SpriteBatch spriteBatch;
    private FitViewport viewport;
    private EntityManager entityManager;
    private float dropTimer;

    @Override
    public void create() {
        assets = new Assets();
        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(8, 5);
        entityManager = new EntityManager(assets.dropSound);

        entityManager.addEntity(new Bucket(assets.bucketSprite, viewport));

        assets.rainMusic.setLooping(true);
        assets.rainMusic.setVolume(.5f);
        assets.rainMusic.play();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        dropTimer += delta;
        if (dropTimer > 1f) {
            dropTimer = 0;
            spawnDrop();
        }

        entityManager.update(delta);

        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();
        spriteBatch.draw(assets.backgroundTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        entityManager.draw(spriteBatch);
        spriteBatch.end();
    }

    private void spawnDrop() {
        float worldWidth = viewport.getWorldWidth();
        float x = MathUtils.random(0f, worldWidth - 1f);
        entityManager.addEntity(new Drop(assets.dropSprite, x, viewport.getWorldHeight()));
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        assets.dispose();
        spriteBatch.dispose();
    }
}
