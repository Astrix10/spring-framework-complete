package dev.astrix.spring.core.scope;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

/**
 * Performs an explicit lookup each time a caller requests a prototype worker.
 */
@Component
public class PrototypeWorkerFactory {

    private final ObjectProvider<PrototypeWorker> workers;

    /**
     * Creates the factory with a provider backed by the Spring BeanFactory.
     *
     * @param workers provider for prototype-scoped workers
     */
    public PrototypeWorkerFactory(ObjectProvider<PrototypeWorker> workers) {
        this.workers = workers;
    }

    /**
     * Obtains a fresh prototype instance from the container.
     *
     * @return a newly created worker instance
     */
    public PrototypeWorker nextWorker() {
        return workers.getObject();
    }
}
