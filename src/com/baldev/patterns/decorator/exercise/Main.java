package com.baldev.patterns.decorator.exercise;

public class Main   {
    public static void main(String[] args) {

        Notification notification = new BasicNotification();
        notification = new EmailNotificationDecorator(notification);
        notification = new SmsNotificationDecorator(notification);
        notification = new SlackNotificationDecorator(notification);

        notification.send("Server is down");
    }
}
