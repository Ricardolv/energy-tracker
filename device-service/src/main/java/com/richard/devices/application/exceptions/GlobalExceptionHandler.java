package com.richard.devices.application.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DeviceAlreadyExistsException.class)
    public ResponseEntity<Map<String, String>> handleDeviceAlreadyExists(DeviceAlreadyExistsException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Conflit data");
        response.put("message", ex.getMessage());

        // Retorna HTTP 409 Conflict
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(DeviceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleDeviceNotFound(DeviceNotFoundException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Resource not found");
        response.put("message", ex.getMessage());

        // Retorna HTTP 404 Not Found
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DeviceTypeNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleDeviceTypeNotFound(DeviceTypeNotFoundException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Resource type not found");
        response.put("message", ex.getMessage());

        // Retorna HTTP 400 DeviceType Not Found
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
