package dev.astrix.spring.core.events;

import java.util.concurrent.atomic.AtomicReference;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Handles OrderPlaced events and retains the latest event for demonstration tests.
 */
@Component
public class OrderPlacedListener {

    private final AtomicReference<OrderPlaced> latestEvent = new AtomicReference<>();

    /**
     * Handles an order-placed event synchronously.
     *
     * @param event published order event
     */
    @EventListener
    public void onOrderPlaced(OrderPlaced event) {
        latestEvent.set(event);
    }

    /**
     * Returns the latest event observed by this listener.
     *
     * @return latest event, or null before the first event
     */
    public OrderPlaced latestEvent() {
        return latestEvent.get();
    }

    /**
     * Clears the observation state between tests.
     */
    public void clear() {
        latestEvent.set(null);
    }
}
