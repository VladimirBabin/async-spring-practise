package com.vladimirbabin.github.async_spring_practice.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.r2dbc.pool")
public record R2dbcPoolProperties(
        int initialSize,
        int maxSize,
        Duration maxAcquireTime,
        Duration maxIdleTime,
        Duration connectTimeout,
        String validationQuery,
        boolean registerJmx
) {}
