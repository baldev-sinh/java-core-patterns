package com.baldev.patterns.bridge.exercise;

public class HighPriorityNotification extends Notification{

    public HighPriorityNotification(MessageSender sender) {
        super(sender);
    }

    @Override
    public void nofifyUser(String message) {
        sender.send("URGENT", "[HIGH PRIORITY] " + message);
    }
}
