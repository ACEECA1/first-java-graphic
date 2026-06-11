package com.walid.starter;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class GameScreen implements Screen {
    private final Main game;
    private final SpriteBatch batch;
    private final FitViewport viewport;
    private final EntityManager entityManager;
    private final HUD hud;
    private float dropTimer;
    private int health = 3;

    public GameScreen(Main game) {
        this.game = game;
        batch = new SpriteBatch();
        viewport = new FitViewport(8, 5);
        entityManager = new EntityManager(game.assets.dropSound);
        hud = new HUD(game.scoreManager);

        entityManager.addEntity(new Bucket(game.assets.bucketTexture, viewport));

        game.assets.rainMusic.setLooping(true);
        game.assets.rainMusic.setVolume(.5f);
        game.assets.rainMusic.play();
    }

    @Override
    public void render(float delta) {
        dropTimer += delta;
        if (dropTimer > 1f) {
            dropTimer = 0;
            spawnDrop();
        }

        int missed = entityManager.update(delta);
        health -= missed;
        game.scoreManager.addScore(entityManager.getAndResetCaughtCount());

        if (health <= 0) {
            game.assets.rainMusic.stop();
            game.scoreManager.saveHighScore();
            game.setScreen(new GameOverScreen(game));
            dispose();
            return;
        }

        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        batch.draw(game.assets.backgroundTexture, 0, 0,
            viewport.getWorldWidth(), viewport.getWorldHeight());
        entityManager.draw(batch);
        batch.end();

        hud.render(health);
    }

    private void spawnDrop() {
        float worldWidth = viewport.getWorldWidth();
        float x = MathUtils.random(0f, worldWidth - 1f);
        entityManager.addEntity(
            new Drop(game.assets.dropTexture, x, viewport.getWorldHeight())
        );
    }

    @Override public void resize(int width, int height) {
        viewport.update(width, height, true);
        hud.resize(width, height);
    }
    @Override public void show() {}
    @Override public void hide() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void dispose() { batch.dispose(); hud.dispose(); }
}
