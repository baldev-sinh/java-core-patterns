package com.baldev.patterns.factory.practice;

public class SmsNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending sms notification");
    }
}
