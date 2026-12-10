package dev.astrix.spring.orders.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Validated transport object for creating a purchase order.
 *
 * @param customerName customer or account display name
 * @param totalAmount order amount in the application's currency
 */
public record CreateOrderRequest(
        @NotBlank @Size(max = 120) String customerName,
        @NotNull @DecimalMin(value = "0.01") BigDecimal totalAmount) {
}
