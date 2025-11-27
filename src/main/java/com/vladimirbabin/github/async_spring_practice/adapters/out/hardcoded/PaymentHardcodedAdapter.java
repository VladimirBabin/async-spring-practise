package com.vladimirbabin.github.async_spring_practice.adapters.out.hardcoded;

import com.vladimirbabin.github.async_spring_practice.application.ports.out.GetPaymentsPort;
import com.vladimirbabin.github.async_spring_practice.domain.model.AccountType;
import com.vladimirbabin.github.async_spring_practice.domain.model.TradePayment;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class PaymentHardcodedAdapter implements GetPaymentsPort {

    @Override
    public Flux<TradePayment> getAllPayments() {

        return Flux.range(1, 10)
                .map(Integer::longValue)
                .flatMap(tradeId -> {
                    LocalDate paymentDate = LocalDate.now().minusDays(tradeId);
                    return Flux.just(
                            // Positive balance
                            TradePayment.builder().id(tradeId * 2 - 1).tradeId(tradeId)
                                    .type(AccountType.BUYER)
                                    .amount(BigDecimal.valueOf(1500))
                                    .currency("USD")
                                    .paymentDate(paymentDate)
                                    .build(),
                            TradePayment.builder()
                                    .id(tradeId * 2)
                                    .tradeId(tradeId)
                                    .type(AccountType.VENDOR)
                                    .amount(BigDecimal.valueOf(1000))
                                    .currency("USD")
                                    .paymentDate(paymentDate).build(),
                            // Negative balance
                            TradePayment.builder()
                                    .id(tradeId * 2 - 1)
                                    .tradeId(tradeId + 10)
                                    .type(AccountType.BUYER)
                                    .amount(BigDecimal.valueOf(1000))
                                    .currency("USD")
                                    .paymentDate(paymentDate).build(),
                            TradePayment.builder()
                                    .id(tradeId * 2)
                                    .tradeId(tradeId + 10)
                                    .type(AccountType.VENDOR)
                                    .amount(BigDecimal.valueOf(1500))
                                    .currency("USD")
                                    .paymentDate(paymentDate).build(),
                            // Zero balance
                            TradePayment.builder()
                                    .id(tradeId * 2 - 1)
                                    .tradeId(tradeId + 20)
                                    .type(AccountType.BUYER)
                                    .amount(BigDecimal.valueOf(1000))
                                    .currency("USD")
                                    .paymentDate(paymentDate).build(),
                            TradePayment.builder()
                                    .id(tradeId * 2)
                                    .tradeId(tradeId + 20)
                                    .type(AccountType.VENDOR)
                                    .amount(BigDecimal.valueOf(1000))
                                    .currency("USD")
                                    .paymentDate(paymentDate).build()
                    );
                });
    }
}
