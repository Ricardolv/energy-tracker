package com.richard.ingestions.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.Instant;

@Builder
public record EnergyUsage (
                Long deviceId,
                double energyConsumed,
                @JsonFormat(shape = JsonFormat.Shape.STRING)
                Instant timestamp) {
}
