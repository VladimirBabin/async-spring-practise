package com.vladimirbabin.github.async_spring_practice.application.ports.in;

import com.vladimirbabin.github.async_spring_practice.domain.dto.TradeCalculationDto;
import reactor.core.publisher.Flux;

public interface TradeCalculationUseCase {
    Flux<TradeCalculationDto> getTradeCalculations();
}
