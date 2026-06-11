package com.walid.starter;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class HUD {
    private final ScoreManager scoreManager;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final FitViewport viewport;

    public HUD(ScoreManager scoreManager) {
        this.scoreManager = scoreManager;
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        font.setColor(Color.WHITE);
        viewport = new FitViewport(800, 500);
    }

    public void render(int health) {
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        font.draw(batch, "Score: " + scoreManager.getScore(), 10, 490);
        font.draw(batch, "Health: " + health, 650, 490);
        batch.end();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
