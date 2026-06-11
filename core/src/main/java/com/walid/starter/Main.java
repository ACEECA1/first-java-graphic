package com.walid.starter;

import com.badlogic.gdx.Game;

public class Main extends Game {
    public Assets assets;
    public ScoreManager scoreManager;

    @Override
    public void create() {
        assets = new Assets();
        scoreManager = new ScoreManager();
        setScreen(new MenuScreen(this));
    }

    @Override
    public void dispose() {
        assets.dispose();
    }
}
