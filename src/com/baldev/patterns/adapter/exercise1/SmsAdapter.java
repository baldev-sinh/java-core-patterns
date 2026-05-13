package com.baldev.patterns.adapter.exercise1;

public class SmsAdapter implements NotificationService{
    private final SmsSender sender = new SmsSender();

    @Override
    public void send(String message) {
        sender.sendSms(message);
    }
}
