package dev.astrix.spring.core.notification;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Application service demonstrating constructor injection and qualifier selection.
 */
@Service
public class NotificationService {

    private final NotificationSender sender;

    /**
     * Creates the service with the explicitly selected notification strategy.
     *
     * @param sender email notification implementation selected by qualifier
     */
    public NotificationService(
            @Qualifier("emailNotificationSender") NotificationSender sender) {
        this.sender = sender;
    }

    /**
     * Sends a notification through the selected strategy.
     *
     * @param recipient destination identifier
     * @param message message body
     * @return delivery receipt from the selected sender
     */
    public String notify(String recipient, String message) {
        return sender.send(recipient, message);
    }
}
