package com.richard.devices.infrastructure.resource.mapper;

import com.richard.devices.infrastructure.persistence.entities.Device;
import com.richard.devices.infrastructure.resource.request.CreateDeviceRequest;
import com.richard.devices.infrastructure.resource.request.UpdateDeviceRequest;
import com.richard.devices.infrastructure.resource.response.DeviceResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DeviceMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Device createRequestToDevice(CreateDeviceRequest request);

    @Mapping(target = "type", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Device updateRequestToDevice(UpdateDeviceRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    DeviceResponse deviceToDeviceResponse(Device device);

    List<DeviceResponse> devicesToDevicesResponse(List<Device> devices);

}
