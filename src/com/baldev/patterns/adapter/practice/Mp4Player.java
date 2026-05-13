package com.baldev.patterns.adapter.practice;

public class Mp4Player implements AdvancedMediaPlayer{
    @Override
    public void play(String fileName) {
        System.out.println("Playing Mp4 file: " + fileName);
    }

}
