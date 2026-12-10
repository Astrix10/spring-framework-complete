package dev.astrix.spring.core.notification;

import org.springframework.stereotype.Component;

/**
 * SMS implementation of the notification delivery strategy.
 */
@Component("smsNotificationSender")
public class SmsNotificationSender implements NotificationSender {

    /**
     * Returns a delivery receipt for the SMS channel.
     *
     * @param recipient destination phone number
     * @param message message body
     * @return SMS-channel receipt
     */
    @Override
    public String send(String recipient, String message) {
        return "sms:" + recipient + ":" + message;
    }
}
