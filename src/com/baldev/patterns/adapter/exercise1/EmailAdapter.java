package com.baldev.patterns.adapter.exercise1;

public class EmailAdapter implements NotificationService{
    private final EmailSender sender = new EmailSender();

    @Override
    public void send(String message) {
        sender.sendMail(message);
    }
}
