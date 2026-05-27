package com.richard.usage.domain.dto;

import lombok.Builder;

import java.util.List;

@Builder
public record Usage(
        Long userId,
        List<Device> devices) {
}
