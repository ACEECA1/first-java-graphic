package com.walid.starter;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public class ScoreManager {
    private final Preferences prefs;
    private int score;

    public ScoreManager() {
        prefs = Gdx.app.getPreferences("MyGame");
    }

    public void addScore(int amount) { score += amount; }
    public int getScore() { return score; }
    public void resetScore() { score = 0; }

    public int getHighScore() {
        return prefs.getInteger("highScore", 0);
    }

    public void saveHighScore() {
        if (score > getHighScore()) {
            prefs.putInteger("highScore", score);
            prefs.flush();
        }
    }
}
