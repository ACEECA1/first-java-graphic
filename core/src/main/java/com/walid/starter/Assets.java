package com.walid.starter;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;

public class Assets {
    public final Texture backgroundTexture;
    public final Texture bucketTexture;
    public final Texture dropTexture;
    public final Sound dropSound;
    public final Music rainMusic;

    public Assets() {
        backgroundTexture = new Texture("background.png");
        System.out.println("Background loaded: " + backgroundTexture.getWidth() + "x" + backgroundTexture.getHeight());
        bucketTexture = new Texture("bucket.png");
        dropTexture = new Texture("drop.png");
        dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3"));
        rainMusic = Gdx.audio.newMusic(Gdx.files.internal("music.mp3"));
    }

    public void dispose() {
        backgroundTexture.dispose();
        bucketTexture.dispose();
        dropTexture.dispose();
        dropSound.dispose();
        rainMusic.dispose();
    }
}
