package com.richard.insight.domain.dto;

import lombok.Builder;

@Builder
public record Insight(
        Long userId,
        String tips,
        double energyUsage
) {
}
