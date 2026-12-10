package dev.astrix.spring.orders.api;

import dev.astrix.spring.orders.domain.PurchaseOrder;
import dev.astrix.spring.orders.service.OrderService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Exposes the purchase-order HTTP resource.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    /**
     * Creates the controller with its application service.
     *
     * @param orderService order use-case service
     */
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Creates an order after validating the request body.
     *
     * @param request validated order request
     * @return 201 response with Location header and response body
     */
    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        PurchaseOrder order = orderService.create(request);
        URI location = URI.create("/api/orders/" + order.getId());
        return ResponseEntity.created(location).body(OrderResponse.from(order));
    }

    /**
     * Lists all orders in the local learning database.
     *
     * @return order response list
     */
    @GetMapping
    public List<OrderResponse> findAll() {
        return orderService.findAll().stream().map(OrderResponse::from).toList();
    }

    /**
     * Retrieves an order by identifier.
     *
     * @param id order identifier
     * @return order response
     */
    @GetMapping("/{id}")
    public OrderResponse findById(@PathVariable Long id) {
        return OrderResponse.from(orderService.findById(id));
    }
}
