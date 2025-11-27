package com.vladimirbabin.github.async_spring_practice.adapters.out.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface TradeRepository extends ReactiveCrudRepository<TradeEntity, Long> {
}
