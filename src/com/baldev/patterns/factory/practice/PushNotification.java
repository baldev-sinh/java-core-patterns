package com.baldev.patterns.factory.practice;

public class PushNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending push notification");
    }
}
