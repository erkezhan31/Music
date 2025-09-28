package com.example.musicplayer;

public class MusicPlayerDemo {
    public static void main(String[] args) {
        MediaPlayer mp3Player = new Mp3Player();
        mp3Player.play("song1.mp3");

        MediaPlayer wavAdapter = new WavAdapter(new WavPlayer());
        wavAdapter.play("song2.wav");

        System.out.println("Both files played successfully!");
    }
}