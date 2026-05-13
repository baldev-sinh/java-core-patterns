package com.baldev.patterns.adapter.practice;

public class AviPlayer implements AdvancedMediaPlayer {
    @Override
    public void play(String fileName) {
        System.out.println("Playing Avi file: " + fileName);
    }
}
