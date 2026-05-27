package com.richard.devices.application.exceptions;

public class DeviceTypeNotFoundException extends RuntimeException {
    public DeviceTypeNotFoundException(String message) {
        super(message);
    }
}
