package com.baldev.patterns.decorator.exercise;

public abstract class NotificationDecorator implements Notification{

    Notification notification;

    public NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    @Override
    public void send(String notification) {
        this.notification.send(notification);
    }
}
