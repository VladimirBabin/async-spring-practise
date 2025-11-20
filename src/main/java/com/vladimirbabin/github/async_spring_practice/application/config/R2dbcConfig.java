package com.vladimirbabin.github.async_spring_practice.application.config;


import io.r2dbc.pool.ConnectionPool;
import io.r2dbc.pool.ConnectionPoolConfiguration;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Configuration
@EnableR2dbcRepositories(basePackages = "com.vladimirbabin.github.async_spring_practice.adapters.out.persistence")
@EnableConfigurationProperties(R2dbcPoolProperties.class)
@RequiredArgsConstructor
public class R2dbcConfig {

    private final R2dbcProperties r2dbcProperties;
    private final R2dbcPoolProperties poolProperties;

    @Bean
    public ConnectionFactory connectionFactory() {
        ConnectionFactoryOptions options = ConnectionFactoryOptions.parse(r2dbcProperties.getUrl())
                .mutate()
                .option(ConnectionFactoryOptions.USER, r2dbcProperties.getUsername())
                .option(ConnectionFactoryOptions.PASSWORD, r2dbcProperties.getPassword())
                .option(ConnectionFactoryOptions.CONNECT_TIMEOUT, poolProperties.connectTimeout())
                .build();

        ConnectionFactory baseFactory = ConnectionFactories.get(options);

        ConnectionPoolConfiguration poolConfig = ConnectionPoolConfiguration.builder(baseFactory)
                .initialSize(poolProperties.initialSize())
                .maxSize(poolProperties.maxSize())
                .maxAcquireTime(poolProperties.maxAcquireTime())
                .maxIdleTime(poolProperties.maxIdleTime())
                .validationQuery(poolProperties.validationQuery())
                .registerJmx(poolProperties.registerJmx())
                .build();

        return new ConnectionPool(poolConfig);
    }

}
