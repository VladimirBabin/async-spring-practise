package com.vladimirbabin.github.async_spring_practice.application.service.observability;

import com.vladimirbabin.github.async_spring_practice.domain.dto.SchedulerStatusDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class SchedulerMonitoringService {

//    public Flux<SchedulerStatusDto> getSchedulerStatus() {
//        return Flux.fromIterable(Schedulers.Factory.all())
//                .map(this::toDto);
//    }

}
