package dev.astrix.spring.core.scope;

import java.util.UUID;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * A prototype-scoped object with an identifier that makes instance identity observable.
 */
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeWorker {

    private final UUID instanceId = UUID.randomUUID();

    /**
     * Returns the unique identifier assigned to this worker instance.
     *
     * @return worker instance identifier
     */
    public UUID instanceId() {
        return instanceId;
    }
}
