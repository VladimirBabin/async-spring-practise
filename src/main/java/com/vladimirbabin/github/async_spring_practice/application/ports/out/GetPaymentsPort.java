package com.vladimirbabin.github.async_spring_practice.application.ports.out;

import com.vladimirbabin.github.async_spring_practice.domain.model.TradePayment;
import reactor.core.publisher.Flux;

public interface GetPaymentsPort {
    Flux<TradePayment> getAllPayments();
}
