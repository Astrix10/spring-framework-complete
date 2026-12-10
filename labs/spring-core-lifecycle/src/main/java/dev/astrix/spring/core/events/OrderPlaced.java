package dev.astrix.spring.core.events;

/**
 * Immutable application event published after an order is placed in this lab.
 *
 * @param orderId identifier of the placed order
 */
public record OrderPlaced(String orderId) {
}
