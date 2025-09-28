package com.example.musicplayer;

public class WavAdapter implements MediaPlayer {
    private final WavPlayer wavPlayer;

    public WavAdapter(WavPlayer wavPlayer) {
        this.wavPlayer = wavPlayer;
    }

    @Override
    public void play(String filename) {
        wavPlayer.playWavFile(filename);
    }
}