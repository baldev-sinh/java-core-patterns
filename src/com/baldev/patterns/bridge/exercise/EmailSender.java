package com.baldev.patterns.bridge.exercise;

public class EmailSender implements MessageSender{


    @Override
    public void send(String subject, String body) {
        System.out.println("Sending EMAIL: " + subject + " -> " + body);
    }
}
