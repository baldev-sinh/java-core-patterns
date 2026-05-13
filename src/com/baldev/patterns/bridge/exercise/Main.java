package com.baldev.patterns.bridge.exercise;

public class Main {
    public static void main(String[] args) {

        Notification notification1 = new NormalNotification(new EmailSender());
        Notification notification2 = new HighPriorityNotification(new SmsSender());
        Notification notification3 = new HighPriorityNotification(new PushSender());

        notification1.nofifyUser("Your report is ready");
        notification2.nofifyUser("Database server is down");
        notification3.nofifyUser("Unauthorized login detected");
    }
}
