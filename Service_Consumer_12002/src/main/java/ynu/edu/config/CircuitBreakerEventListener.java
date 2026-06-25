package ynu.edu.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class CircuitBreakerEventListener {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public CircuitBreakerEventListener(CircuitBreakerRegistry circuitBreakerRegistry) {
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    @PostConstruct
    public void init() {
        circuitBreakerRegistry.circuitBreaker("breakB").getEventPublisher()
            .onStateTransition(event -> {
                System.out.println("【breakB】断路器状态变化: " + event.getStateTransition());
            });
    }
}
