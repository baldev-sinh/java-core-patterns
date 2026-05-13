package com.baldev.patterns.factory.practice;

public class Main {

    public static void main(String[] args) {
        Notification notification = NotificationFactory.createNotification(NotificationType.EMAIL);
        notification.send();
    }
}
