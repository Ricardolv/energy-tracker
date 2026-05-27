package com.richard.devices.infrastructure.resource.request;

import com.richard.devices.infrastructure.persistence.enums.DeviceType;

import com.richard.devices.infrastructure.resource.validation.EnumNamePattern;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CreateDeviceRequest {
    private String name;

    @EnumNamePattern(regexp = "SPEAKER|CAMERA|THERMOSTAT|LIGHT|LOCK|DOORBELL")
    @NotNull
    private DeviceType type;
    private String location;
    private Long userId;
}
