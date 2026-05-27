package com.richard.devices.infrastructure.persistence.enums;

import com.richard.devices.application.exceptions.DeviceTypeNotFoundException;

import static java.util.Objects.isNull;

public enum DeviceType {

    SPEAKER,            //ALTO-FALANTE
    CAMERA,             //CÂMERA
    THERMOSTAT,         //TERMOSTATO
    LIGHT,              //LUZ
    LOCK,               //FECHADURA
    DOORBELL;            //CAMPAINHA

    public static DeviceType validate(String value) {
        if (isNull(value)) {
            throw new DeviceTypeNotFoundException("Enum cannot be null");
        }

        for (DeviceType type : DeviceType.values()) {
            if (type.name().equals(value)) {
                return type; // Encontrou, está válido
            }
        }

        throw new DeviceTypeNotFoundException("Value invalid: " + value +
                ". Expecting one of these: " + java.util.Arrays.toString(DeviceType.values()));
    }
}
