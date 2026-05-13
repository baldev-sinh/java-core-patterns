package com.baldev.patterns.bridge.prodgrade;

public record NotificationMessage(
        String title,
        String body,
        NotificationPriority priority
) {
}
