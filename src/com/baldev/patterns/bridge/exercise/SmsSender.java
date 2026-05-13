package com.baldev.patterns.bridge.exercise;

public class SmsSender implements MessageSender{
    @Override
    public void send(String subject, String body) {
        System.out.println("Sending SMS: " + subject + " -> " + body);
    }
}
