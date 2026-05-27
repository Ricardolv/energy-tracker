package com.richard.devices.infrastructure.resource;

import com.richard.devices.domain.DeviceService;
import com.richard.devices.infrastructure.persistence.entities.Device;
import com.richard.devices.infrastructure.resource.mapper.DeviceMapper;
import com.richard.devices.infrastructure.resource.request.CreateDeviceRequest;
import com.richard.devices.infrastructure.resource.request.UpdateDeviceRequest;
import com.richard.devices.infrastructure.resource.response.DeviceResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@Validated
@RequestMapping("/api/v1/device")
public class DeviceResource {

    private final DeviceService service;
    private final DeviceMapper mapper;

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody CreateDeviceRequest request) {
        Device created = service.create(mapper.createRequestToDevice(request));
        return new ResponseEntity<>(mapper.deviceToDeviceResponse(created), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeviceResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.deviceToDeviceResponse(service.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id,
                                         @RequestBody UpdateDeviceRequest request) {
        Device device = mapper.updateRequestToDevice(request);
        service.update(id, request.getType(), device);
        return ResponseEntity.ok("User updated successfully");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DeviceResponse>> getAllDevicesByUserId(
            @PathVariable Long userId) {
        List<Device> devices = service.getAllByUserId(userId);
        return ResponseEntity.ok(mapper.devicesToDevicesResponse(devices));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
