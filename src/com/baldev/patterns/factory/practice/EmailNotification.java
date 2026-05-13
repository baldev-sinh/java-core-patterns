package com.baldev.patterns.factory.practice;

public class EmailNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending email notification");
    }
}
