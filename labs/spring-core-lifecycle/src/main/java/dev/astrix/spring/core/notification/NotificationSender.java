package dev.astrix.spring.core.notification;

/**
 * Represents a delivery strategy used by the notification application service.
 */
public interface NotificationSender {

    /**
     * Delivers a message to a recipient using the implementation's channel.
     *
     * @param recipient destination identifier
     * @param message message body
     * @return a stable description of the delivery operation for this lab
     */
    String send(String recipient, String message);
}
