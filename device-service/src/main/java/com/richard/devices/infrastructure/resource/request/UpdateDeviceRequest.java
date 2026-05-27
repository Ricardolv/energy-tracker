package com.richard.devices.infrastructure.resource.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class UpdateDeviceRequest {
    private String name;
    private String type;
    private String location;
    private Long userId;
}
