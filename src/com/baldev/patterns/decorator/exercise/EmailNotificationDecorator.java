package com.baldev.patterns.decorator.exercise;

public class EmailNotificationDecorator extends NotificationDecorator{

    public EmailNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String notification) {
        super.send(notification);
        System.out.println("Sending email: " + notification);
    }
}
