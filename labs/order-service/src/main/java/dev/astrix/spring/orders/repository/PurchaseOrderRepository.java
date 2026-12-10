package dev.astrix.spring.orders.repository;

import dev.astrix.spring.orders.domain.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data repository for purchase-order persistence operations.
 */
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
}
