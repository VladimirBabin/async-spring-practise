package com.vladimirbabin.github.async_spring_practice.application.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Hooks;
import reactor.core.scheduler.Schedulers;

/**
 * Enables Micrometer-backed metrics and context propagation for Reactor.
 */
@Configuration
public class ReactorMetricsConfig {

    @PostConstruct
    public void enableReactorMetrics() {
        Schedulers.enableMetrics();
        Hooks.enableAutomaticContextPropagation();
    }
}
