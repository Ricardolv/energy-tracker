package com.richard.devices.infrastructure.resource.response;

import com.richard.devices.infrastructure.persistence.enums.DeviceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DeviceResponse {
    private Long id;
    private String name;
    private DeviceType type;
    private String location;
    private Long userId;
}
