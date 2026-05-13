package com.baldev.patterns.factory.practice;

public class WhatsAppNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending whatsapp notification");
    }
}
