package dev.astrix.spring.core.notification;

import org.springframework.stereotype.Component;

/**
 * Email implementation of the notification delivery strategy.
 */
@Component("emailNotificationSender")
public class EmailNotificationSender implements NotificationSender {

    /**
     * Returns a delivery receipt for the email channel.
     *
     * @param recipient destination email address
     * @param message message body
     * @return email-channel receipt
     */
    @Override
    public String send(String recipient, String message) {
        return "email:" + recipient + ":" + message;
    }
}
