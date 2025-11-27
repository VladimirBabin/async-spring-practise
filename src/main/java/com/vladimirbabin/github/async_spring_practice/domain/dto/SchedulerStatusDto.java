package com.vladimirbabin.github.async_spring_practice.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * A DTO representing the real-time status of a Reactor scheduler.
 */
@Data
@Builder
public class SchedulerStatusDto {
    private String name;
    private String type;
    private String backingClass;
    private List<ThreadStateDto> threads;
}
