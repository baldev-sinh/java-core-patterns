package com.baldev.patterns.adapter.practice;

public class Main {

    public static void main(String[] args) {
        MediaPlayer player = new AudioPlayer();

        player.play("mp3", "song.mp3");
        player.play("mp4", "movie.mp4");
        player.play("vlc", "lecture.vlc");
        player.play("avi", "video.avi");
    }


}
