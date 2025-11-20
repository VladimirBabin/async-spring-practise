package com.vladimirbabin.github.async_spring_practice.adapters.out.persistence;

import com.vladimirbabin.github.async_spring_practice.adapters.out.persistence.mapper.TradeMapper;
import com.vladimirbabin.github.async_spring_practice.application.ports.out.GetTradesPort;
import com.vladimirbabin.github.async_spring_practice.domain.model.Trade;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TradePersistenceAdapter implements GetTradesPort {

    private final TradeRepository tradeRepository;
    private final TradeMapper tradeMapper;

    @Override
    public Flux<Trade> getAllTrades() {
        return tradeRepository.findAll()
                .map(tradeMapper::toDomain);
    }

}
