package com.vladimirbabin.github.async_spring_practice.application.ports.out;

import com.vladimirbabin.github.async_spring_practice.domain.model.Trade;
import reactor.core.publisher.Flux;

public interface GetTradesPort {
    Flux<Trade> getAllTrades();
}
