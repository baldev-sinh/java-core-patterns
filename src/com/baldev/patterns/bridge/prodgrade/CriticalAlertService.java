package com.baldev.patterns.bridge.prodgrade;

public class CriticalAlertService extends NotificationService {

    protected CriticalAlertService(NotificationChannel channel) {
        super(channel);
    }

    @Override
    public void send(String message) {
        NotificationMessage notification =
                new NotificationMessage(
                        "Critical Alert",
                        message,
                        NotificationPriority.CRITICAL
                );
        getChannel().send(notification);
    }
}
