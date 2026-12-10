package dev.astrix.spring.core;

import static org.assertj.core.api.Assertions.assertThat;

import dev.astrix.spring.core.events.OrderEventPublisher;
import dev.astrix.spring.core.events.OrderPlaced;
import dev.astrix.spring.core.events.OrderPlacedListener;
import dev.astrix.spring.core.notification.NotificationSender;
import dev.astrix.spring.core.notification.NotificationService;
import dev.astrix.spring.core.scope.PrototypeWorkerFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

/**
 * Verifies container wiring, scopes, and application event behavior using a real context.
 */
@SpringBootTest
class SpringCoreLifecycleApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private PrototypeWorkerFactory workerFactory;

    @Autowired
    private OrderEventPublisher eventPublisher;

    @Autowired
    private OrderPlacedListener eventListener;

    /**
     * Resets the listener's test observation before each test.
     */
    @BeforeEach
    void resetListener() {
        eventListener.clear();
    }

    @Test
    void selectsTheQualifiedNotificationSender() {
        assertThat(applicationContext.getBeanNamesForType(NotificationSender.class))
                .containsExactlyInAnyOrder(
                        "emailNotificationSender", "smsNotificationSender");

        assertThat(notificationService.notify("learner@example.com", "Welcome"))
                .isEqualTo("email:learner@example.com:Welcome");
    }

    @Test
    void singletonServiceIsSharedWithinTheApplicationContext() {
        NotificationService first =
                applicationContext.getBean(NotificationService.class);
        NotificationService second =
                applicationContext.getBean(NotificationService.class);

        assertThat(first).isSameAs(second);
        assertThat(first).isSameAs(notificationService);
    }

    @Test
    void providerReturnsDistinctPrototypeInstances() {
        var first = workerFactory.nextWorker();
        var second = workerFactory.nextWorker();

        assertThat(first).isNotSameAs(second);
        assertThat(first.instanceId()).isNotEqualTo(second.instanceId());
    }

    @Test
    void publishingAnApplicationEventInvokesItsListener() {
        eventPublisher.publishOrderPlaced("ORDER-1001");

        assertThat(eventListener.latestEvent())
                .isEqualTo(new OrderPlaced("ORDER-1001"));
    }
}
