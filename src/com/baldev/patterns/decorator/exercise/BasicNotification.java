package com.baldev.patterns.decorator.exercise;

public class BasicNotification implements Notification{


    @Override
    public void send(String notification) {
        System.out.println("Basic notification: " + notification);
    }
}
