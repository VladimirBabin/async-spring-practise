package com.vladimirbabin.github.async_spring_practice.application.service;

import com.vladimirbabin.github.async_spring_practice.application.ports.in.TradeCalculationUseCase;
import com.vladimirbabin.github.async_spring_practice.application.ports.out.GetPaymentsPort;
import com.vladimirbabin.github.async_spring_practice.application.ports.out.GetTradesPort;
import com.vladimirbabin.github.async_spring_practice.domain.dto.TradeCalculationDto;
import com.vladimirbabin.github.async_spring_practice.domain.model.Trade;
import com.vladimirbabin.github.async_spring_practice.domain.model.TradePayment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TradeCalculationsService implements TradeCalculationUseCase {

    private final GetTradesPort getTradesPort;
    private final GetPaymentsPort getPaymentsPort;

    private final TradeMetricsCalculator tradeMetricsCalculator;
    private final TradePaymentMetricsCalculator tradePaymentMetricsCalculator;

    @Override
    public Flux<TradeCalculationDto> getTradeCalculations() {
        Mono<Map<Long, List<TradePayment>>> paymentsByTrade =
                getPaymentsPort.getAllPayments()
                        .collectMultimap(TradePayment::getTradeId)
                        .map(multiMap -> multiMap.entrySet().stream()
                                .collect(Collectors.toMap(
                                        Map.Entry::getKey,
                                        entry -> List.copyOf(entry.getValue()))))
                        .cache();

        return paymentsByTrade.flatMapMany(map ->
                getTradesPort.getAllTrades()
                        .map(trade -> buildDto(trade, map))
        );
    }

    private TradeCalculationDto buildDto(Trade trade, Map<Long, List<TradePayment>> payments) {
        List<TradePayment> paymentsForTrade = payments.getOrDefault(trade.getId(), List.of());
        return TradeCalculationDto.builder()
                .tradeId(trade.getId())
                .grossProfit(tradeMetricsCalculator.calculateGrossProfit(trade))
                .costOfGoods(tradeMetricsCalculator.calculateCostOfGoods(trade))
                .balance(tradePaymentMetricsCalculator.calculateTradePaymentsBalance(paymentsForTrade))
                .build();
    }

}
