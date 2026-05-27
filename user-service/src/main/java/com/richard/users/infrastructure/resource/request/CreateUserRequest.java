package com.richard.users.infrastructure.resource.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest {

    private String name;
    private String surname;

    @Email
    @NotBlank
    private String email;
    private String address;
    private boolean alerting;
    private double energyAlertingThreshold;
}
