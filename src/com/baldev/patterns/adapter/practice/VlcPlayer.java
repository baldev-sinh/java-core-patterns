package com.baldev.patterns.adapter.practice;

public class VlcPlayer implements AdvancedMediaPlayer {
    @Override
    public void play(String fileName) {
        System.out.println("Playing Vlc file: " + fileName);
    }

}
