package dev.astrix.spring.orders;

import static org.assertj.core.api.Assertions.assertThat;

import dev.astrix.spring.orders.api.CreateOrderRequest;
import dev.astrix.spring.orders.domain.PurchaseOrder;
import dev.astrix.spring.orders.service.OrderService;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verifies that the Boot context starts and the JPA-backed order use case works.
 */
@SpringBootTest
class OrderServiceApplicationTests {

    @Autowired
    private OrderService orderService;

    @Test
    void contextLoads() {
        assertThat(orderService).isNotNull();
    }

    @Test
    void createsAndReadsAnOrder() {
        PurchaseOrder created = orderService.create(
                new CreateOrderRequest("Ada Lovelace", new BigDecimal("125.50")));

        PurchaseOrder found = orderService.findById(created.getId());

        assertThat(found.getCustomerName()).isEqualTo("Ada Lovelace");
        assertThat(found.getTotalAmount()).isEqualByComparingTo("125.50");
        assertThat(found.getCreatedAt()).isNotNull();
    }
}
