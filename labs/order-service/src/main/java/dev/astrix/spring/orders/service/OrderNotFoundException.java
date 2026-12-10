package dev.astrix.spring.orders.service;

/**
 * Signals that the requested order does not exist.
 */
public class OrderNotFoundException extends RuntimeException {

    /**
     * Creates a not-found exception for the specified identifier.
     *
     * @param id requested order identifier
     */
    public OrderNotFoundException(Long id) {
        super("Order %d was not found".formatted(id));
    }
}
