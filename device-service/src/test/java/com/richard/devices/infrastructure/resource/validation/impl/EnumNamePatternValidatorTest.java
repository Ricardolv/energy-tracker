package com.richard.devices.infrastructure.resource.validation.impl;

import com.richard.devices.infrastructure.persistence.enums.DeviceType;
import com.richard.devices.infrastructure.resource.validation.EnumNamePattern;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnumNamePatternValidatorTest {

    @Mock
    private ConstraintValidatorContext context;

    private EnumNamePatternValidator validator;

    @BeforeEach
    void setUp() {
        validator = new EnumNamePatternValidator();
    }

    @Test
    void initialize_shouldCompileValidRegex() {
        var annotation = mockAnnotation("^[A-Z]+$");

        assertDoesNotThrow(() -> validator.initialize(annotation));
    }

    @Test
    void initialize_shouldThrowIllegalArgumentExceptionForInvalidRegex() {
        var annotation = mockAnnotation("[invalid");

        assertThrows(IllegalArgumentException.class, () -> validator.initialize(annotation));
    }

    @Test
    void isValid_shouldReturnTrueWhenValueIsNull() {
        validator.initialize(mockAnnotation(".*"));

        assertTrue(validator.isValid(null, context));
    }

    @Test
    void isValid_shouldReturnTrueWhenNameMatchesPattern() {
        validator.initialize(mockAnnotation("^[A-Z]+$"));

        assertTrue(validator.isValid(DeviceType.SPEAKER, context));
    }

    @Test
    void isValid_shouldReturnFalseWhenNameDoesNotMatchPattern() {
        validator.initialize(mockAnnotation("^S.*"));

        assertFalse(validator.isValid(DeviceType.CAMERA, context));
    }

    private EnumNamePattern mockAnnotation(String regexp) {
        var annotation = mock(EnumNamePattern.class);
        when(annotation.regexp()).thenReturn(regexp);
        return annotation;
    }
}
