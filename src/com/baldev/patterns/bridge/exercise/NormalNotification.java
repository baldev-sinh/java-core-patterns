package com.baldev.patterns.bridge.exercise;

public class NormalNotification extends Notification{

    public NormalNotification(MessageSender sender) {
        super(sender);
    }

    @Override
    public void nofifyUser(String message) {
        sender.send("Normal Notification", message);
    }
}
