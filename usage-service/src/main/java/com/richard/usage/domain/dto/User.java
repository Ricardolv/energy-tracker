package com.richard.usage.domain.dto;

import lombok.Builder;

@Builder
public record User(
        Long id,
        String name,
        String surname,
        String email,
        String address,
        boolean alerting,
        double energyAlertingThreshold
) {
}
