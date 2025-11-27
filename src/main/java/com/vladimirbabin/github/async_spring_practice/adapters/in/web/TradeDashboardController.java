package com.vladimirbabin.github.async_spring_practice.adapters.in.web;

import com.vladimirbabin.github.async_spring_practice.application.ports.in.TradeCalculationUseCase;
import com.vladimirbabin.github.async_spring_practice.application.service.observability.SchedulerMonitoringService;
import com.vladimirbabin.github.async_spring_practice.domain.dto.SchedulerStatusDto;
import com.vladimirbabin.github.async_spring_practice.domain.dto.TradeCalculationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/dashboards")
@RequiredArgsConstructor
public class TradeDashboardController {

    private final TradeCalculationUseCase tradeCalculationUseCase;
    private final SchedulerMonitoringService schedulerMonitoringService;


    @GetMapping("/trade-calculations")
    public Flux<TradeCalculationDto> getTradeCalculations() {
        return tradeCalculationUseCase.getTradeCalculations();
    }

    @GetMapping("/scheduler-status")
    public Flux<SchedulerStatusDto> schedulerStatus() {
        return schedulerMonitoringService.getSchedulerStatus();
    }

}
