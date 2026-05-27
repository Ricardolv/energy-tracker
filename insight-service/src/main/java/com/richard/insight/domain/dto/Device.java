package com.richard.insight.domain.dto;

import lombok.Builder;

@Builder
public record Device(
        Long id,
        String name,
        String type,
        String location,
        double energyConsumed
) {
}
