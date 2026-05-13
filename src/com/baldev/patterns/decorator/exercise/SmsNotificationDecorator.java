package com.baldev.patterns.decorator.exercise;

public class SmsNotificationDecorator extends NotificationDecorator{

    public SmsNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String notification) {
        super.send(notification);
        System.out.println("Sending SMS: " + notification);
    }
}
