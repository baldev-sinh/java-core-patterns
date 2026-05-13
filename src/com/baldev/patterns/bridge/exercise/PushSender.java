package com.baldev.patterns.bridge.exercise;

public class PushSender implements MessageSender{


    @Override
    public void send(String subject, String body) {
        System.out.println("Sending PUSH: " + subject + " -> " + body);
    }
}
