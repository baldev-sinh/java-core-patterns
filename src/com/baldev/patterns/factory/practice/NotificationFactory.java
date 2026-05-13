package com.baldev.patterns.factory.practice;

public class NotificationFactory {
    public static Notification createNotification(NotificationType type){
        return switch (type){
            case EMAIL -> new EmailNotification();
            case SMS -> new SmsNotification();
            case PUSH -> new PushNotification();
            case WHATSAPP -> new WhatsAppNotification();
            default -> throw new IllegalArgumentException("Unsupported notification type: "+type);
        };
    }
}
