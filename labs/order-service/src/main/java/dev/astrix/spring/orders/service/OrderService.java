package dev.astrix.spring.orders.service;

import dev.astrix.spring.orders.api.CreateOrderRequest;
import dev.astrix.spring.orders.domain.PurchaseOrder;
import dev.astrix.spring.orders.repository.PurchaseOrderRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Coordinates order use cases and owns the persistence transaction boundary.
 */
@Service
public class OrderService {

    private final PurchaseOrderRepository repository;

    /**
     * Creates the service with its required persistence collaborator.
     *
     * @param repository Spring Data repository for purchase orders
     */
    public OrderService(PurchaseOrderRepository repository) {
        this.repository = repository;
    }

    /**
     * Creates and persists an order.
     *
     * @param request validated order creation request
     * @return persisted purchase order
     */
    @Transactional
    public PurchaseOrder create(CreateOrderRequest request) {
        return repository.save(new PurchaseOrder(request.customerName(), request.totalAmount()));
    }

    /**
     * Returns all orders, newest first by database identifier for this starter lab.
     *
     * @return persisted orders
     */
    @Transactional(readOnly = true)
    public List<PurchaseOrder> findAll() {
        return repository.findAll();
    }

    /**
     * Finds one order by identifier.
     *
     * @param id order identifier
     * @return matching order
     * @throws OrderNotFoundException when the identifier is unknown
     */
    @Transactional(readOnly = true)
    public PurchaseOrder findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }
}
