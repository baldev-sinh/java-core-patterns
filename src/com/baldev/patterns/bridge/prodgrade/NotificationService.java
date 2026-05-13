package com.baldev.patterns.bridge.prodgrade;

import java.util.Objects;

public abstract class NotificationService {

    private final NotificationChannel channel;

    protected NotificationService(NotificationChannel channel){
        this.channel = Objects.requireNonNull(channel);
    }

    protected NotificationChannel getChannel(){
        return channel;
    }

    public abstract void send(String message);
}
