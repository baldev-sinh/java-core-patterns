package com.baldev.patterns.adapter.exercise1;

public class Main {
    public static void main(String[] args) {
        NotificationService email = new EmailAdapter();
        email.send("Server started");

        NotificationService sms = new SmsAdapter();
        sms.send("OTP sent");
    }
}
