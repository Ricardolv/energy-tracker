package com.richard.devices.infrastructure.persistence.repositories;

import com.richard.devices.infrastructure.persistence.entities.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeviceRespository extends JpaRepository<Device, Long> {
    List<Device> findAllByUserId(final Long userId);
}

