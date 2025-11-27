package com.vladimirbabin.github.async_spring_practice.application.service.observability;

import com.vladimirbabin.github.async_spring_practice.domain.dto.SchedulerStatusDto;
import com.vladimirbabin.github.async_spring_practice.domain.dto.ThreadStateDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchedulerMonitoringService {

    public Flux<SchedulerStatusDto> getSchedulerStatus() {
        return Flux.fromIterable(List.of(
                toDto("parallel", Schedulers.parallel()),
                toDto("boundedElastic", Schedulers.boundedElastic()),
                toDto("single", Schedulers.single())
        ));
    }

    private SchedulerStatusDto toDto(String name, Scheduler scheduler) {
        return SchedulerStatusDto.builder()
                .name(name)
                .type(scheduler.getClass().getSimpleName())
                .backingClass(scheduler.toString())
                .threads(findThreadsByPrefix(name))
                .build();
    }

    private List<ThreadStateDto> findThreadsByPrefix(String prefix) {
        return Thread.getAllStackTraces().keySet().stream()
                .filter(t -> t.getName().startsWith(prefix))
                .map(t -> ThreadStateDto.builder()
                        .id(t.threadId())
                        .name(t.getName())
                        .state(t.getState())
                        .build())
                .toList();
    }

}
