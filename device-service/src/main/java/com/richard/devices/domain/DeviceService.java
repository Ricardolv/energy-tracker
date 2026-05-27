package com.richard.devices.domain;

import com.richard.devices.application.exceptions.DeviceNotFoundException;
import com.richard.devices.infrastructure.persistence.entities.Device;
import com.richard.devices.infrastructure.persistence.enums.DeviceType;
import com.richard.devices.infrastructure.persistence.repositories.DeviceRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Objects.nonNull;
import static org.apache.commons.lang3.StringUtils.isNotBlank;

@RequiredArgsConstructor
@Service
public class DeviceService {

    private final DeviceRespository repository;

    public Device create(final Device device) {
        return repository.save(device);
    }

    public Device getById(final Long id) {
        return findById(id);
    }

    public void update(final Long id, final String type, final Device device) {

        if (isNotBlank(type)) {
            DeviceType deviceType = DeviceType.validate(type);
            device.setType(deviceType);
        }

        Device deviceBase = findById(id);

        if (isNotBlank(device.getName())) {
            deviceBase.setName(device.getName());
        }

        if (isNotBlank(device.getLocation())) {
            deviceBase.setLocation(device.getLocation());
        }

        if (nonNull(device.getType())) {
            deviceBase.setType(device.getType());
        }

        if (nonNull(device.getUserId())) {
            deviceBase.setUserId(device.getUserId());
        }

        repository.save(deviceBase);
    }

    public List<Device> getAllByUserId(final Long userId) {
        return repository.findAllByUserId(userId)
                .stream()
                .toList();
    }

    public void delete(final Long id) {
        Device deviceBase = findById(id);
        repository.delete(deviceBase);
    }

    private Device findById(final Long id) throws DeviceNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found with id {}" + id));
    }

}
