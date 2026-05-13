package com.baldev.patterns.decorator.exercise;

public class SlackNotificationDecorator extends NotificationDecorator{

    public SlackNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String notification) {
        super.send(notification);
        System.out.println("Sending Slack notification: " + notification);
    }
}
