package com.richard.devices.infrastructure.resource.request;

import com.richard.devices.infrastructure.persistence.enums.DeviceType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DeviceRequest {
    private String name;

    @NotNull
    private DeviceType type;
    private String location;
    private Long userId;
}
