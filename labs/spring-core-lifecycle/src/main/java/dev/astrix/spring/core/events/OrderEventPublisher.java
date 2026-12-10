package dev.astrix.spring.core.events;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Publishes application facts without depending on concrete listener classes.
 */
@Component
public class OrderEventPublisher {

    private final ApplicationEventPublisher publisher;

    /**
     * Creates the publisher adapter.
     *
     * @param publisher Spring's application event publisher
     */
    public OrderEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    /**
     * Publishes an order-placed event to listeners in the current application context.
     *
     * @param orderId identifier of the placed order
     */
    public void publishOrderPlaced(String orderId) {
        publisher.publishEvent(new OrderPlaced(orderId));
    }
}
