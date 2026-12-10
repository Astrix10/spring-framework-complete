package dev.astrix.spring.orders.api;

import dev.astrix.spring.orders.domain.PurchaseOrder;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * Public representation of an order; persistence internals are not exposed.
 *
 * @param id generated order identifier
 * @param customerName customer display name
 * @param totalAmount order total
 * @param createdAt creation instant
 */
public record OrderResponse(Long id, String customerName, BigDecimal totalAmount, Instant createdAt) {

    /**
     * Maps a persistence entity to the API response representation.
     *
     * @param order persisted purchase order
     * @return response DTO
     */
    public static OrderResponse from(PurchaseOrder order) {
        return new OrderResponse(order.getId(), order.getCustomerName(),
                order.getTotalAmount(), order.getCreatedAt());
    }
}
