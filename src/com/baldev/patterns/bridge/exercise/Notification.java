package com.baldev.patterns.bridge.exercise;

public abstract class Notification {

    protected final MessageSender sender;

    public Notification(MessageSender sender) {
        if(sender == null){
            throw new IllegalArgumentException("MessageSender cannot be null");
        }
        this.sender = sender;
    }

    public abstract void nofifyUser(String message);
}
