package com.walid.starter;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Assets {
    public final Texture backgroundTexture;
    public final Sprite bucketSprite;
    public final Sprite dropSprite;
    public final Sound dropSound;
    public final Music rainMusic;

    public Assets() {
        backgroundTexture = new Texture("background.png");
        bucketSprite = new Sprite(new Texture("bucket.png"));
        dropSprite = new Sprite(new Texture("drop.png"));
        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3"));
        rainMusic = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));
    }

    public void dispose() {
        backgroundTexture.dispose();
        bucketSprite.getTexture().dispose();
        dropSprite.getTexture().dispose();
        dropSound.dispose();
        rainMusic.dispose();
    }
}
